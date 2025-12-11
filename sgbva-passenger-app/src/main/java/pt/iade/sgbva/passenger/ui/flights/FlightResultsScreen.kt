package pt.iade.sgbva.passenger.ui.flights

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.iade.sgbva.passenger.R
import pt.iade.sgbva.passenger.data.model.VooDto
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightResultsScreen(
    viewModel: FlightSearchViewModel = viewModel(),
    onBack: () -> Unit
) {
    val resultsState by viewModel.resultsState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.results_title)) },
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                resultsState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                resultsState.errorMessage != null -> {
                    Text(
                        text = resultsState.errorMessage ?: stringResource(R.string.error_network),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        color = MaterialTheme.colorScheme.error
                    )
                }
                resultsState.flights.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.no_flights_found),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(resultsState.flights) { flight ->
                            FlightCard(flight)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FlightCard(flight: VooDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.flight_code, flight.idVoo),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Divider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = flight.origem,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "→",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = flight.destino,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
            Text(
                text = stringResource(
                    R.string.flight_departure,
                    formatDateTime(flight.partidaUTC, formatter)
                ),
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = stringResource(
                    R.string.flight_arrival,
                    formatDateTime(flight.chegadaUTC, formatter)
                ),
                style = MaterialTheme.typography.bodyMedium
            )

            Divider()

            Text(
                text = stringResource(R.string.flight_price, flight.precoTotal),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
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
