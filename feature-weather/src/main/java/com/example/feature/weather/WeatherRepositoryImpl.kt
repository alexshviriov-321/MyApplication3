package com.example.feature.weather

import com.example.feature.weather.api.Weather
import com.example.feature.weather.api.WeatherRepository
import jakarta.inject.Inject

class WeatherRepositoryImpl @Inject constructor() : WeatherRepository {
    override suspend fun getWeather(lat: Double, lon: Double): Weather {
        val response = RetrofitClient.api.getWeather(lat, lon)
        return Weather(temperature = response.current.temperature)
    }
}
