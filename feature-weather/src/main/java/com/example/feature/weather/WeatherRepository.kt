package com.example.feature.weather

import jakarta.inject.Inject

interface WeatherRepository {
    suspend fun getWeather(lat: Double, lon: Double): WeatherResponse
}


class WeatherRepositoryImpl @Inject constructor(): WeatherRepository {
    override suspend fun getWeather(lat: Double, lon: Double): WeatherResponse {
        return RetrofitClient.api.getWeather(lat, lon)
    }
}