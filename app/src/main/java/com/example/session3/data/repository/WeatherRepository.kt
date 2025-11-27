package com.example.session3.data.repository

import com.example.session3.data.model.WeatherResponse
import com.example.session3.data.network.RetrofitClient
import com.example.session3.data.network.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 天气数据仓库
 * 负责数据获取和业务逻辑处理
 */
class WeatherRepository {

    private val apiService: WeatherApiService = RetrofitClient.weatherApiService

    /**
     * 获取天气信息
     * @param cityCode 城市编码，如"110101"代表北京市东城区
     * @return Result包装的天气响应数据
     */
    suspend fun getWeatherInfo(cityCode: String): Result<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getWeatherInfo(
                    cityCode = cityCode,
                    extensions = "all",
                    apiKey = WeatherApiService.API_KEY
                )

                if (response.status == "1" && response.forecasts.isNotEmpty()) {
                    Result.success(response)
                } else {
                    Result.failure(Exception("获取天气信息失败: ${response.info}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
