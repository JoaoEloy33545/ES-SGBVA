package pt.iade.sgbva.passenger

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import pt.iade.sgbva.passenger.ui.checkin.CheckInViewModel

@ExperimentalCoroutinesApi
class CheckInViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: CheckInViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CheckInViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `updateNumReserva should update numReserva in state`() {
        // Given
        val numReserva = "RES001"

        // When
        viewModel.updateNumReserva(numReserva)

        // Then
        assert(viewModel.startState.value.numReserva == numReserva)
    }

    @Test
    fun `updateIdentificacao should update identificacao in state`() {
        // Given
        val identificacao = "123456789"

        // When
        viewModel.updateIdentificacao(identificacao)

        // Then
        assert(viewModel.startState.value.identificacao == identificacao)
    }

    @Test
    fun `validateAndStartCheckIn should fail when numReserva is blank`() {
        // Given
        viewModel.updateNumReserva("")
        viewModel.updateIdentificacao("123456789")

        // When
        val result = viewModel.validateAndStartCheckIn()

        // Then
        assert(!result)
        assert(viewModel.startState.value.errorMessage != null)
    }

    @Test
    fun `validateAndStartCheckIn should fail when identificacao is blank`() {
        // Given
        viewModel.updateNumReserva("RES001")
        viewModel.updateIdentificacao("")

        // When
        val result = viewModel.validateAndStartCheckIn()

        // Then
        assert(!result)
        assert(viewModel.startState.value.errorMessage != null)
    }

    @Test
    fun `selectSeat should update selectedSeatId in state`() {
        // Given
        val seatId = 1L

        // When
        viewModel.selectSeat(seatId)

        // Then
        assert(viewModel.seatSelectionState.value.selectedSeatId == seatId)
    }

    @Test
    fun `clearError should clear error message`() {
        // Given
        viewModel.updateNumReserva("")
        viewModel.validateAndStartCheckIn()
        assert(viewModel.startState.value.errorMessage != null)

        // When
        viewModel.clearError()

        // Then
        assert(viewModel.startState.value.errorMessage == null)
    }

    @Test
    fun `resetCheckIn should reset all states`() {
        // Given
        viewModel.updateNumReserva("RES001")
        viewModel.updateIdentificacao("123456789")
        viewModel.selectSeat(1L)

        // When
        viewModel.resetCheckIn()

        // Then
        assert(viewModel.startState.value.numReserva == "")
        assert(viewModel.startState.value.identificacao == "")
        assert(viewModel.seatSelectionState.value.selectedSeatId == null)
        assert(viewModel.seatSelectionState.value.checkInResponse == null)
        assert(viewModel.boardingPassState.value.cartaoEmbarque == null)
    }
}
