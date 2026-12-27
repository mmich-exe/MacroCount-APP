package com.example.macrocount

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.macrocount.data.AppDatabase
import com.example.macrocount.repository.AlimentoRepository
import com.example.macrocount.screens.HomeScreen
import com.example.macrocount.ui.theme.MacroCountTheme
import com.example.macrocount.viewmodel.HomeViewModel
import com.example.macrocount.viewmodel.HomeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getInstance(applicationContext)
        val repository = AlimentoRepository(database.alimentoDao())

        setContent {
            MacroCountTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val viewModel: HomeViewModel = viewModel(factory = HomeViewModelFactory(repository))
                    HomeScreen(viewModel = viewModel)
                }
            }
        }
    }
}
