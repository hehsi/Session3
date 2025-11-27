package com.example.session3.data.network

import com.example.session3.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * 高德天气API服务接口
 */
interface WeatherApiService {

    @GET("v3/weather/weatherInfo")
    suspend fun getWeatherInfo(
        @Query("city") cityCode: String,
        @Query("extensions") extensions: String = "all",
        @Query("key") apiKey: String
    ): WeatherResponse

    companion object {
        const val BASE_URL = "https://restapi.amap.com/"
        const val API_KEY = "f2dcddaac2d2c9e25a36d25200ade121"
    }
}
