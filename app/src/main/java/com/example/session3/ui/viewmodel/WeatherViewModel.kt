package com.example.session3.ui.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.session3.data.model.WeatherUiState
import com.example.session3.data.repository.WeatherRepository
import kotlinx.coroutines.launch

/**
 * 天气ViewModel
 * 管理UI状态和业务逻辑
 */
class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _uiState = mutableStateOf<WeatherUiState>(WeatherUiState.Loading)
    val uiState: State<WeatherUiState> = _uiState

    private val _cityCode = mutableStateOf("110101") // 默认北京市东城区
    val cityCode: State<String> = _cityCode

    init {
        // 应用启动时自动加载天气
        loadWeather()
    }

    /**
     * 加载天气数据
     */
    fun loadWeather() {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading

            val result = repository.getWeatherInfo(_cityCode.value)

            _uiState.value = result.fold(
                onSuccess = { response ->
                    if (response.forecasts.isNotEmpty()) {
                        WeatherUiState.Success(response.forecasts[0])
                    } else {
                        WeatherUiState.Error("暂无天气数据")
                    }
                },
                onFailure = { exception ->
                    WeatherUiState.Error(exception.message ?: "网络请求失败")
                }
            )
        }
    }

    /**
     * 更新城市编码并重新加载
     */
    fun updateCityCode(newCityCode: String) {
        _cityCode.value = newCityCode
        loadWeather()
    }
}
