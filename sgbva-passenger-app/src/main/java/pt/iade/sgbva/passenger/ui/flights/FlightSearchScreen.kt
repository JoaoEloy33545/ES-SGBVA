package pt.iade.sgbva.passenger.ui.flights

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.iade.sgbva.passenger.R
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightSearchScreen(
    viewModel: FlightSearchViewModel = viewModel(),
    onSearchSuccess: () -> Unit
) {
    val searchState by viewModel.searchState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.search_title)) },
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
            // Origem
            OutlinedTextField(
                value = searchState.origem,
                onValueChange = { viewModel.updateOrigem(it) },
                label = { Text(stringResource(R.string.label_origem)) },
                placeholder = { Text(stringResource(R.string.hint_origem)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Destino
            OutlinedTextField(
                value = searchState.destino,
                onValueChange = { viewModel.updateDestino(it) },
                label = { Text(stringResource(R.string.label_destino)) },
                placeholder = { Text(stringResource(R.string.hint_destino)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Data de Ida
            val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            OutlinedTextField(
                value = searchState.dataIda.format(dateFormatter),
                onValueChange = {},
                label = { Text(stringResource(R.string.label_data_ida)) },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    TextButton(onClick = {
                        val date = searchState.dataIda
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                viewModel.updateDataIda(
                                    java.time.LocalDate.of(year, month + 1, dayOfMonth)
                                )
                            },
                            date.year,
                            date.monthValue - 1,
                            date.dayOfMonth
                        ).show()
                    }) {
                        Text(stringResource(R.string.select_date))
                    }
                }
            )

            // Número de Passageiros
            OutlinedTextField(
                value = searchState.numPassageiros,
                onValueChange = { viewModel.updateNumPassageiros(it) },
                label = { Text(stringResource(R.string.label_num_passageiros)) },
                placeholder = { Text(stringResource(R.string.hint_num_passageiros)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            // Error message
            searchState.errorMessage?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Search Button
            Button(
                onClick = {
                    viewModel.clearError()
                    if (viewModel.validateAndSearch()) {
                        onSearchSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = !searchState.isLoading
            ) {
                if (searchState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text(stringResource(R.string.btn_search))
                }
            }
        }
    }
}
