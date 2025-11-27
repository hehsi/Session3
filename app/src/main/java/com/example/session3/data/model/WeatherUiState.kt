package com.example.session3.data.model

/**
 * UI状态封装
 */
sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val forecast: Forecast) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}
