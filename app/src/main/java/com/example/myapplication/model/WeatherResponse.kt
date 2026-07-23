package com.example.myapplication.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse (
    val latitude: Double,
    val longitude: Double,
    val current: CurrentWeather
)

data class CurrentWeather(
    val time: String,
    @SerializedName("temperature_2m")
    val temperature: Double
)