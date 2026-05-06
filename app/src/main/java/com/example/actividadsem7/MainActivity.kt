package com.example.actividadsem7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.actividadsem7.ui.screens.AnimalFormScreen
import com.example.actividadsem7.ui.screens.AnimalListScreen
import com.example.actividadsem7.ui.theme.ActividadSem7Theme
import com.example.actividadsem7.viewmodel.AnimalViewModel

class MainActivity : ComponentActivity() {
    private val animalViewModel: AnimalViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadSem7Theme {
                AnimalApp(animalViewModel)
            }
        }
    }
}

@Composable
fun AnimalApp(viewModel: AnimalViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            AnimalListScreen(
                viewModel = viewModel,
                onNavigateToAdd = { navController.navigate("form") }
            )
        }
        composable("form") {
            AnimalFormScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
