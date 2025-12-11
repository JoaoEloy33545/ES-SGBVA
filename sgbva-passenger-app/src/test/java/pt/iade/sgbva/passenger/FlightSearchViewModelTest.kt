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
import pt.iade.sgbva.passenger.ui.flights.FlightSearchViewModel
import java.time.LocalDate

@ExperimentalCoroutinesApi
class FlightSearchViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: FlightSearchViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = FlightSearchViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `updateOrigem should update origem in state`() {
        // Given
        val origem = "Lisboa"

        // When
        viewModel.updateOrigem(origem)

        // Then
        assert(viewModel.searchState.value.origem == origem)
    }

    @Test
    fun `updateDestino should update destino in state`() {
        // Given
        val destino = "Porto"

        // When
        viewModel.updateDestino(destino)

        // Then
        assert(viewModel.searchState.value.destino == destino)
    }

    @Test
    fun `updateDataIda should update dataIda in state`() {
        // Given
        val data = LocalDate.of(2025, 12, 15)

        // When
        viewModel.updateDataIda(data)

        // Then
        assert(viewModel.searchState.value.dataIda == data)
    }

    @Test
    fun `updateNumPassageiros should update numPassageiros in state`() {
        // Given
        val numPassageiros = "3"

        // When
        viewModel.updateNumPassageiros(numPassageiros)

        // Then
        assert(viewModel.searchState.value.numPassageiros == numPassageiros)
    }

    @Test
    fun `validateAndSearch should fail when origem is blank`() {
        // Given
        viewModel.updateOrigem("")
        viewModel.updateDestino("Porto")
        viewModel.updateNumPassageiros("2")

        // When
        val result = viewModel.validateAndSearch()

        // Then
        assert(!result)
        assert(viewModel.searchState.value.errorMessage != null)
    }

    @Test
    fun `validateAndSearch should fail when destino is blank`() {
        // Given
        viewModel.updateOrigem("Lisboa")
        viewModel.updateDestino("")
        viewModel.updateNumPassageiros("2")

        // When
        val result = viewModel.validateAndSearch()

        // Then
        assert(!result)
        assert(viewModel.searchState.value.errorMessage != null)
    }

    @Test
    fun `validateAndSearch should fail when numPassageiros is invalid`() {
        // Given
        viewModel.updateOrigem("Lisboa")
        viewModel.updateDestino("Porto")
        viewModel.updateNumPassageiros("0")

        // When
        val result = viewModel.validateAndSearch()

        // Then
        assert(!result)
        assert(viewModel.searchState.value.errorMessage != null)
    }

    @Test
    fun `validateAndSearch should fail when numPassageiros is not a number`() {
        // Given
        viewModel.updateOrigem("Lisboa")
        viewModel.updateDestino("Porto")
        viewModel.updateNumPassageiros("abc")

        // When
        val result = viewModel.validateAndSearch()

        // Then
        assert(!result)
        assert(viewModel.searchState.value.errorMessage != null)
    }

    @Test
    fun `clearError should clear error message`() {
        // Given
        viewModel.updateOrigem("")
        viewModel.validateAndSearch()
        assert(viewModel.searchState.value.errorMessage != null)

        // When
        viewModel.clearError()

        // Then
        assert(viewModel.searchState.value.errorMessage == null)
    }
}
