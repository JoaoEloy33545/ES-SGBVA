package pt.iade.sgbva.passenger.ui.checkin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.iade.sgbva.passenger.R
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatSelectionScreen(
    viewModel: CheckInViewModel = viewModel(),
    onBack: () -> Unit,
    onSeatConfirmed: () -> Unit
) {
    val seatSelectionState by viewModel.seatSelectionState.collectAsState()
    val boardingPassState by viewModel.boardingPassState.collectAsState()

    // Navigate when seat is confirmed
    LaunchedEffect(boardingPassState.cartaoEmbarque) {
        if (boardingPassState.cartaoEmbarque != null) {
            onSeatConfirmed()
        }
    }

    val checkInResponse = seatSelectionState.checkInResponse

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.seat_selection_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = stringResource(R.string.btn_back))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        if (checkInResponse == null) {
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Flight Info Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(
                                R.string.flight_info,
                                checkInResponse.idVoo,
                                checkInResponse.origem,
                                checkInResponse.destino
                            ),
                            style = MaterialTheme.typography.titleMedium
                        )
                        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                        Text(
                            text = stringResource(
                                R.string.departure_time,
                                formatDateTime(checkInResponse.partidaUTC, formatter)
                            ),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Text(
                    text = stringResource(R.string.available_seats),
                    style = MaterialTheme.typography.titleMedium
                )

                // Seat List
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(checkInResponse.lugaresDisponiveis) { seat ->
                        SeatCard(
                            seat = seat,
                            isSelected = seatSelectionState.selectedSeatId == seat,
                            onSelect = { viewModel.selectSeat(seat) }
                        )
                    }
                }

                // Error message
                seatSelectionState.errorMessage?.let { error ->
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                // Confirm Button
                Button(
                    onClick = { viewModel.confirmSeat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = seatSelectionState.selectedSeatId != null && !seatSelectionState.isLoading
                ) {
                    if (seatSelectionState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text(stringResource(R.string.btn_confirm_seat))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeatCard(
    seat: String,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onSelect,
        border = if (isSelected) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Lugar $seat",
                style = MaterialTheme.typography.bodyLarge
            )
            if (isSelected) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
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
