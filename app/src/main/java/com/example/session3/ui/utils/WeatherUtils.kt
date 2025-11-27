package com.example.session3.ui.utils

/**
 * 天气工具类
 * 提供天气类型和图标映射
 */
object WeatherUtils {

    /**
     * 根据天气描述返回对应的emoji图标
     */
    fun getWeatherEmoji(weather: String): String {
        return when {
            weather.contains("晴") -> "☀️"
            weather.contains("多云") -> "⛅"
            weather.contains("阴") -> "☁️"
            weather.contains("雨") -> when {
                weather.contains("小雨") -> "🌦️"
                weather.contains("中雨") -> "🌧️"
                weather.contains("大雨") || weather.contains("暴雨") -> "⛈️"
                else -> "🌧️"
            }
            weather.contains("雪") -> "❄️"
            weather.contains("雾") || weather.contains("霾") -> "🌫️"
            weather.contains("风") -> "💨"
            weather.contains("雷") -> "⚡"
            else -> "🌤️"
        }
    }

    /**
     * 获取星期的中文显示
     */
    fun getWeekdayInChinese(week: String): String {
        return when (week) {
            "1" -> "周一"
            "2" -> "周二"
            "3" -> "周三"
            "4" -> "周四"
            "5" -> "周五"
            "6" -> "周六"
            "7" -> "周日"
            else -> week
        }
    }

    /**
     * 格式化日期显示
     */
    fun formatDate(date: String): String {
        // 输入格式: 2024-01-15
        // 输出格式: 01/15
        return try {
            val parts = date.split("-")
            if (parts.size == 3) {
                "${parts[1]}/${parts[2]}"
            } else {
                date
            }
        } catch (e: Exception) {
            date
        }
    }

    /**
     * 根据温度返回颜色建议
     */
    fun getTemperatureColorHint(temp: String): String {
        return try {
            val tempValue = temp.toIntOrNull() ?: return ""
            when {
                tempValue >= 35 -> "炎热"
                tempValue >= 28 -> "较热"
                tempValue >= 20 -> "舒适"
                tempValue >= 10 -> "凉爽"
                tempValue >= 0 -> "较冷"
                else -> "寒冷"
            }
        } catch (e: Exception) {
            ""
        }
    }
}
