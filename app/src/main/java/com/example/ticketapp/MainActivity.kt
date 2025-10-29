package com.example.ticketapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ticketapp.ui.theme.TicketAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicketAppTheme {
                Surface {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "signin") {
                        composable("signin") { SignInScreen(navController) }
                        composable("home") { HomeScreen(navController) }
                        composable("details") { EventDetailsScreen(navController) }
                        composable("payment") { PaymentScreen(navController) }
                    }
                }
            }
        }
    }
}
