package pt.iade.sgbva.passenger.ui.checkin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.iade.sgbva.passenger.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckInStartScreen(
    viewModel: CheckInViewModel = viewModel(),
    onCheckInSuccess: () -> Unit
) {
    val startState by viewModel.startState.collectAsState()
    val seatSelectionState by viewModel.seatSelectionState.collectAsState()

    // Navigate when check-in starts successfully
    LaunchedEffect(seatSelectionState.checkInResponse) {
        if (seatSelectionState.checkInResponse != null) {
            onCheckInSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.checkin_title)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Número da Reserva
            OutlinedTextField(
                value = startState.numReserva,
                onValueChange = { viewModel.updateNumReserva(it) },
                label = { Text(stringResource(R.string.label_num_reserva)) },
                placeholder = { Text(stringResource(R.string.hint_num_reserva)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Identificação
            OutlinedTextField(
                value = startState.identificacao,
                onValueChange = { viewModel.updateIdentificacao(it) },
                label = { Text(stringResource(R.string.label_identificacao)) },
                placeholder = { Text(stringResource(R.string.hint_identificacao)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Error message
            startState.errorMessage?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Start Check-in Button
            Button(
                onClick = {
                    viewModel.clearError()
                    viewModel.validateAndStartCheckIn()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !startState.isLoading
            ) {
                if (startState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text(stringResource(R.string.btn_start_checkin))
                }
            }
        }
    }
}
