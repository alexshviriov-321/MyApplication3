package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.myapplication.network.RetrofitClient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch



class WeatherViewModel : ViewModel() {

    fun loadWeather() {
        viewModelScope.launch {
            try {
                delay(3000)
                val response = RetrofitClient.api.getWeather(
                    latitude = 35.17,
                    longitude = 33.36
                )
                temperature = response.current.temperature
                weatherError = ""
            } catch (e: Exception) {
                weatherError = "Error weather update"
            }
        }

    }
    var temperature by mutableStateOf<Double?>(null)
        private set

    var weatherError by mutableStateOf("")
        private set
}