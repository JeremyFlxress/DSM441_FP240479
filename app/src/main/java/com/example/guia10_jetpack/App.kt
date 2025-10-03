package com.example.guia10_jetpack
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.guia10_jetpack.navigation.AppNavHost

@Composable
fun ComposeCarrerasApp() {
    val navController = rememberNavController()
    MaterialTheme {
        AppNavHost(navController = navController)
    }
}
