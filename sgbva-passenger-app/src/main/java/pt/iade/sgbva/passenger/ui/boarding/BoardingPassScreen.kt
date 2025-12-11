package pt.iade.sgbva.passenger.ui.boarding

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import pt.iade.sgbva.passenger.R
import pt.iade.sgbva.passenger.data.model.CartaoEmbarque
import pt.iade.sgbva.passenger.ui.checkin.CheckInViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BoardingPassScreen(
    viewModel: CheckInViewModel = viewModel(),
    onFinish: () -> Unit
) {
    val boardingPassState by viewModel.boardingPassState.collectAsState()
    val cartao = boardingPassState.cartaoEmbarque

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.boarding_pass_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        if (cartao == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.boarding_pass_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        BoardingPassField(
                            label = stringResource(R.string.label_flight),
                            value = cartao.idVoo
                        )

                        BoardingPassField(
                            label = stringResource(R.string.label_route),
                            value = stringResource(R.string.route_format, cartao.origem, cartao.destino)
                        )

                        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                        BoardingPassField(
                            label = stringResource(R.string.label_departure_time),
                            value = formatDateTime(cartao.partidaUTC, formatter)
                        )

                        BoardingPassField(
                            label = stringResource(R.string.label_seat),
                            value = cartao.lugar
                        )

                        BoardingPassField(
                            label = stringResource(R.string.label_boarding_group),
                            value = cartao.grupoEmbarque
                        )

                        BoardingPassField(
                            label = stringResource(R.string.label_gate_close),
                            value = formatDateTime(cartao.horaFechoGate, formatter)
                        )

                        Divider()

                        // QR Code
                        val qrBitmap = remember(cartao.qrCode) {
                            generateQRCode(cartao.qrCode)
                        }

                        qrBitmap?.let { bitmap ->
                            Image(
                                bitmap = bitmap.asImageBitmap(),
                                contentDescription = "QR Code",
                                modifier = Modifier
                                    .size(200.dp)
                                    .align(Alignment.CenterHorizontally)
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        viewModel.resetCheckIn()
                        onFinish()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(stringResource(R.string.btn_finish))
                }
            }
        }
    }
}

@Composable
fun BoardingPassField(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

private fun generateQRCode(content: String): Bitmap? {
    return try {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, 512, 512)
        val width = bitMatrix.width
        val height = bitMatrix.height
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
        for (x in 0 until width) {
            for (y in 0 until height) {
                bitmap.setPixel(x, y, if (bitMatrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
            }
        }
        bitmap
    } catch (e: Exception) {
        null
    }
}

private fun formatDateTime(dateTimeStr: String, formatter: DateTimeFormatter): String {
    return try {
        val dateTime = LocalDateTime.parse(dateTimeStr)
        dateTime.format(formatter)
    } catch (e: Exception) {
        dateTimeStr
    }
}
