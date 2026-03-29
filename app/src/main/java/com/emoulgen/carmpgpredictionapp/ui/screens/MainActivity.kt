package com.emoulgen.carmpgpredictionapp.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.emoulgen.carmpgpredictionapp.ui.navigation.Screen
import com.emoulgen.carmpgpredictionapp.ui.theme.CarMPGPredictionAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarMPGPredictionAppTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Screen.Main.route) {
                    composable(Screen.Main.route) {
                        CarMileagePredictorScreen(navController = navController)
                    }
                    composable(Screen.CarDetail.route) { backStackEntry ->
                        val encodedName = backStackEntry.arguments?.getString("carName") ?: ""
                        val carName = java.net.URLDecoder.decode(encodedName, "UTF-8")
                        CarDetailScreen(carName = carName, navController = navController)
                    }
                }
            }
        }
    }
}
