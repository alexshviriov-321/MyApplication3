package com.example.feature.weather

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository
) : ViewModel() {

    fun loadWeather() {
        viewModelScope.launch {
            try {
                val response = weatherRepository.getWeather(35.17, 33.36)   // ← через репозиторий
                temperature = response.current.temperature
                weatherError = ""
            } catch (e: Exception) {
                weatherError = "Error uploading weather info"
            }
        }
    }
    var temperature by mutableStateOf<Double?>(null)
        private set

    var weatherError by mutableStateOf("")
        private set
}