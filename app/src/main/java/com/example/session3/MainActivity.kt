package com.example.session3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.session3.ui.screen.WeatherScreen
import com.example.session3.ui.theme.Session3Theme
import com.example.session3.ui.viewmodel.WeatherViewModel


/**
 * 天气应用主Activity
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Session3Theme {
                val viewModel: WeatherViewModel = viewModel()
                val uiState by viewModel.uiState

                WeatherScreen(
                    uiState = uiState,
                    onRefresh = { viewModel.loadWeather() },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}