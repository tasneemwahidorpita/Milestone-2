package com.example.carcompare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.carcompare.data.repository.CarRepository
import com.example.carcompare.ui.auth.AuthScreen
import com.example.carcompare.ui.auth.AuthViewModel
import com.example.carcompare.ui.compare.CompareScreen
import com.example.carcompare.ui.compare.CompareViewModel
import com.example.carcompare.ui.detail.DetailScreen
import com.example.carcompare.ui.home.HomeScreen
import com.example.carcompare.ui.theme.CarCompareTheme
import com.example.carcompare.ui.wishlist.WishlistScreen
import com.example.carcompare.ui.wishlist.WishlistViewModel

class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels()
    private val compareViewModel: CompareViewModel by viewModels()
    private val wishlistViewModel: WishlistViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarCompareTheme {
                val authUiState by authViewModel.uiState.collectAsState()
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = if (authUiState.userSession?.isAuthenticated == true) "home" else "auth"
                ) {
                    composable("auth") {
                        AuthScreen(
                            viewModel = authViewModel,
                            onAuthSuccess = {
                                navController.navigate("home") {
                                    popUpTo("auth") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("home") {
                        HomeScreen(
                            userSession = authUiState.userSession,
                            wishlistViewModel = wishlistViewModel,
                            onLogout = {
                                authViewModel.logout()
                                navController.navigate("auth") {
                                    popUpTo("home") { inclusive = true }
                                }
                            },
                            onNavigateToCompare = {
                                navController.navigate("compare")
                            },
                            onNavigateToDetail = { carId ->
                                compareViewModel.setupComparisonForCar(carId)
                                navController.navigate("detail/$carId")
                            },
                            onNavigateToWishlist = {
                                navController.navigate("wishlist")
                            }
                        )
                    }

                    composable(
                        route = "detail/{carId}",
                        arguments = listOf(navArgument("carId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val carId = backStackEntry.arguments?.getInt("carId") ?: 1
                        DetailScreen(
                            carId = carId,
                            onBackClick = {
                                navController.popBackStack()
                            },
                            onNavigateToCompareWith = { primaryId, rivalId ->
                                compareViewModel.setupPair(primaryId, rivalId)
                                navController.navigate("compare")
                            }
                        )
                    }

                    composable("wishlist") {
                        WishlistScreen(
                            viewModel = wishlistViewModel,
                            onNavigateToHome = {
                                navController.navigate("home") {
                                    popUpTo("wishlist") { inclusive = true }
                                }
                            },
                            onNavigateToCompare = {
                                navController.navigate("compare")
                            },
                            onNavigateToDetail = { carId ->
                                compareViewModel.setupComparisonForCar(carId)
                                navController.navigate("detail/$carId")
                            }
                        )
                    }

                    composable("compare") {
                        CompareScreen(
                            viewModel = compareViewModel,
                            onBackClick = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
