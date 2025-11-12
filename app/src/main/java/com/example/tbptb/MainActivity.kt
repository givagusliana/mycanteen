// com.example.tbptb/MainActivity.kt

package com.example.tbptb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tbptb.ui.HomeScreen
import com.example.tbptb.ui.LoginScreen

object Screen {
    const val LOGIN = "login"
    const val HOME = "home"
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    // ViewModel diinisialisasi di level navigasi
    val cartViewModel: CartViewModel = viewModel()

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.LOGIN) {

        composable(Screen.LOGIN) {
            LoginScreen(
                viewModel = cartViewModel,
                onLoginSuccess = {
                    // Navigasi ke HOME dan hapus LOGIN dari stack (agar user tidak bisa Back)
                    navController.navigate(Screen.HOME) {
                        popUpTo(Screen.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.HOME) {
            HomeScreen(
                cartViewModel = cartViewModel,
                onCartClick = {
                    // TODO: Tambahkan navigasi ke Cart Screen di sini
                }
            )
        }
    }
}