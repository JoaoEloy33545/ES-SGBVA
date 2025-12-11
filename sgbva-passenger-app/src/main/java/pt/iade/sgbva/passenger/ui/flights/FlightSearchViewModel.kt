package pt.iade.sgbva.passenger.ui.flights

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.iade.sgbva.passenger.data.model.VooDto
import pt.iade.sgbva.passenger.data.repository.VooRepository
import pt.iade.sgbva.passenger.util.AirportCodeMapper
import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class FlightSearchUiState(
    val origem: String = "",
    val destino: String = "",
    val dataIda: LocalDate = LocalDate.now(),
    val numPassageiros: String = "1",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class FlightResultsUiState(
    val flights: List<VooDto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class FlightSearchViewModel : ViewModel() {

    private val repository = VooRepository()

    private val _searchState = MutableStateFlow(FlightSearchUiState())
    val searchState: StateFlow<FlightSearchUiState> = _searchState.asStateFlow()

    private val _resultsState = MutableStateFlow(FlightResultsUiState())
    val resultsState: StateFlow<FlightResultsUiState> = _resultsState.asStateFlow()

    fun updateOrigem(origem: String) {
        _searchState.value = _searchState.value.copy(origem = origem)
    }

    fun updateDestino(destino: String) {
        _searchState.value = _searchState.value.copy(destino = destino)
    }

    fun updateDataIda(data: LocalDate) {
        _searchState.value = _searchState.value.copy(dataIda = data)
    }

    fun updateNumPassageiros(num: String) {
        _searchState.value = _searchState.value.copy(numPassageiros = num)
    }

    fun validateAndSearch(): Boolean {
        val state = _searchState.value

        if (state.origem.isBlank()) {
            _searchState.value = state.copy(errorMessage = "Origem é obrigatória")
            return false
        }

        if (state.destino.isBlank()) {
            _searchState.value = state.copy(errorMessage = "Destino é obrigatório")
            return false
        }

        val numPass = state.numPassageiros.toIntOrNull()
        if (numPass == null || numPass < 1) {
            _searchState.value = state.copy(errorMessage = "Número de passageiros inválido")
            return false
        }

        searchFlights()
        return true
    }

    private fun searchFlights() {
        val state = _searchState.value
        viewModelScope.launch {
            _resultsState.value = _resultsState.value.copy(isLoading = true, errorMessage = null)

            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
            val dataIdaStr = state.dataIda.format(formatter)

            // Convert city names to airport codes
            val origemCode = AirportCodeMapper.toAirportCode(state.origem)
            val destinoCode = AirportCodeMapper.toAirportCode(state.destino)

            val result = repository.pesquisarVoos(
                origem = origemCode,
                destino = destinoCode,
                dataIda = dataIdaStr,
                numPassageiros = state.numPassageiros.toInt()
            )

            result.onSuccess { flights ->
                _resultsState.value = FlightResultsUiState(
                    flights = flights,
                    isLoading = false
                )
            }.onFailure { error ->
                _resultsState.value = FlightResultsUiState(
                    isLoading = false,
                    errorMessage = error.message ?: "Erro ao pesquisar voos"
                )
            }
        }
    }

    fun clearError() {
        _searchState.value = _searchState.value.copy(errorMessage = null)
    }
}
