package pt.iade.sgbva.passenger.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import pt.iade.sgbva.passenger.ui.boarding.BoardingPassScreen
import pt.iade.sgbva.passenger.ui.checkin.CheckInStartScreen
import pt.iade.sgbva.passenger.ui.checkin.CheckInViewModel
import pt.iade.sgbva.passenger.ui.checkin.SeatSelectionScreen
import pt.iade.sgbva.passenger.ui.flights.FlightResultsScreen
import pt.iade.sgbva.passenger.ui.flights.FlightSearchScreen
import pt.iade.sgbva.passenger.ui.flights.FlightSearchViewModel
import pt.iade.sgbva.passenger.ui.home.HomeScreen
import pt.iade.sgbva.passenger.ui.theme.SGBVATheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SGBVATheme {
                SGBVAApp()
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object FlightSearch : Screen("flight_search")
    object FlightResults : Screen("flight_results")
    object CheckInStart : Screen("checkin_start")
    object SeatSelection : Screen("seat_selection")
    object BoardingPass : Screen("boarding_pass")
}

@Composable
fun SGBVAApp() {
    val navController = rememberNavController()

    // Shared ViewModels
    val flightSearchViewModel: FlightSearchViewModel = viewModel()
    val checkInViewModel: CheckInViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onSearchFlights = {
                    navController.navigate(Screen.FlightSearch.route)
                },
                onCheckIn = {
                    navController.navigate(Screen.CheckInStart.route)
                }
            )
        }

        composable(Screen.FlightSearch.route) {
            FlightSearchScreen(
                viewModel = flightSearchViewModel,
                onSearchSuccess = {
                    navController.navigate(Screen.FlightResults.route)
                }
            )
        }

        composable(Screen.FlightResults.route) {
            FlightResultsScreen(
                viewModel = flightSearchViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.CheckInStart.route) {
            CheckInStartScreen(
                viewModel = checkInViewModel,
                onCheckInSuccess = {
                    navController.navigate(Screen.SeatSelection.route)
                }
            )
        }

        composable(Screen.SeatSelection.route) {
            SeatSelectionScreen(
                viewModel = checkInViewModel,
                onBack = {
                    navController.popBackStack()
                },
                onSeatConfirmed = {
                    navController.navigate(Screen.BoardingPass.route)
                }
            )
        }

        composable(Screen.BoardingPass.route) {
            BoardingPassScreen(
                viewModel = checkInViewModel,
                onFinish = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
