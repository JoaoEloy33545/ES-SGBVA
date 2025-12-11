package pt.iade.sgbva.passenger.ui.checkin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pt.iade.sgbva.passenger.data.model.CartaoEmbarque
import pt.iade.sgbva.passenger.data.model.IniciarCheckInResponse
import pt.iade.sgbva.passenger.data.repository.CheckInRepository

data class CheckInStartUiState(
    val numReserva: String = "",
    val identificacao: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class SeatSelectionUiState(
    val checkInResponse: IniciarCheckInResponse? = null,
    val selectedSeatId: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class BoardingPassUiState(
    val cartaoEmbarque: CartaoEmbarque? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class CheckInViewModel : ViewModel() {

    private val repository = CheckInRepository()

    private val _startState = MutableStateFlow(CheckInStartUiState())
    val startState: StateFlow<CheckInStartUiState> = _startState.asStateFlow()

    private val _seatSelectionState = MutableStateFlow(SeatSelectionUiState())
    val seatSelectionState: StateFlow<SeatSelectionUiState> = _seatSelectionState.asStateFlow()

    private val _boardingPassState = MutableStateFlow(BoardingPassUiState())
    val boardingPassState: StateFlow<BoardingPassUiState> = _boardingPassState.asStateFlow()

    // Store credentials for later use
    private var currentNumReserva: String = ""
    private var currentIdentificacao: String = ""

    fun updateNumReserva(numReserva: String) {
        _startState.value = _startState.value.copy(numReserva = numReserva)
    }

    fun updateIdentificacao(identificacao: String) {
        _startState.value = _startState.value.copy(identificacao = identificacao)
    }

    fun validateAndStartCheckIn(): Boolean {
        val state = _startState.value

        if (state.numReserva.isBlank()) {
            _startState.value = state.copy(errorMessage = "Número de reserva é obrigatório")
            return false
        }

        if (state.identificacao.isBlank()) {
            _startState.value = state.copy(errorMessage = "Identificação é obrigatória")
            return false
        }

        startCheckIn()
        return true
    }

    private fun startCheckIn() {
        val state = _startState.value
        currentNumReserva = state.numReserva
        currentIdentificacao = state.identificacao

        viewModelScope.launch {
            _startState.value = _startState.value.copy(isLoading = true, errorMessage = null)

            val result = repository.iniciarCheckIn(
                numReserva = state.numReserva,
                identificacao = state.identificacao
            )

            result.onSuccess { response ->
                _startState.value = _startState.value.copy(isLoading = false)
                _seatSelectionState.value = SeatSelectionUiState(
                    checkInResponse = response
                )
            }.onFailure { error ->
                _startState.value = _startState.value.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Erro ao iniciar check-in"
                )
            }
        }
    }

    fun selectSeat(seatId: String) {
        _seatSelectionState.value = _seatSelectionState.value.copy(selectedSeatId = seatId)
    }

    fun confirmSeat() {
        val seatId = _seatSelectionState.value.selectedSeatId ?: return

        viewModelScope.launch {
            _seatSelectionState.value = _seatSelectionState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            val result = repository.confirmarLugar(
                numReserva = currentNumReserva,
                identificacao = currentIdentificacao,
                idLugar = seatId
            )

            result.onSuccess { cartao ->
                _seatSelectionState.value = _seatSelectionState.value.copy(isLoading = false)
                _boardingPassState.value = BoardingPassUiState(cartaoEmbarque = cartao)
            }.onFailure { error ->
                _seatSelectionState.value = _seatSelectionState.value.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Erro ao confirmar lugar"
                )
            }
        }
    }

    fun clearError() {
        _startState.value = _startState.value.copy(errorMessage = null)
    }

    fun resetCheckIn() {
        _startState.value = CheckInStartUiState()
        _seatSelectionState.value = SeatSelectionUiState()
        _boardingPassState.value = BoardingPassUiState()
        currentNumReserva = ""
        currentIdentificacao = ""
    }
}
