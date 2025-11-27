package com.example.session3.data.model

import com.google.gson.annotations.SerializedName

/**
 * 天气API响应数据模型
 */
data class WeatherResponse(
    @SerializedName("status")
    val status: String,

    @SerializedName("count")
    val count: String,

    @SerializedName("info")
    val info: String,

    @SerializedName("infocode")
    val infoCode: String,

    @SerializedName("forecasts")
    val forecasts: List<Forecast>
)

data class Forecast(
    @SerializedName("city")
    val city: String,

    @SerializedName("adcode")
    val adCode: String,

    @SerializedName("province")
    val province: String,

    @SerializedName("reporttime")
    val reportTime: String,

    @SerializedName("casts")
    val casts: List<Cast>
)

data class Cast(
    @SerializedName("date")
    val date: String,

    @SerializedName("week")
    val week: String,

    @SerializedName("dayweather")
    val dayWeather: String,

    @SerializedName("nightweather")
    val nightWeather: String,

    @SerializedName("daytemp")
    val dayTemp: String,

    @SerializedName("nighttemp")
    val nightTemp: String,

    @SerializedName("daywind")
    val dayWind: String,

    @SerializedName("nightwind")
    val nightWind: String,

    @SerializedName("daypower")
    val dayPower: String,

    @SerializedName("nightpower")
    val nightPower: String,

    @SerializedName("daytemp_float")
    val dayTempFloat: String,

    @SerializedName("nighttemp_float")
    val nightTempFloat: String
)
