package com.example.feature.contacts

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature.weather.api.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    private val contactRepository: ContactRepository,
    private val weatherRepository: WeatherRepository
) : ViewModel() {

    val contacts: StateFlow<List<Contact>> = contactRepository.contacts

    var temperature by mutableStateOf<Double?>(null)
        private set

    var weatherError by mutableStateOf("")
        private set

    fun loadWeather() {
        viewModelScope.launch {
            try {
                val weather = weatherRepository.getWeather(35.17, 33.36)
                temperature = weather.temperature
                weatherError = ""
            } catch (e: Exception) {
                weatherError = "Error uploading weather info"
            }
        }
    }

    var name by mutableStateOf("")
        private set

    var phone by mutableStateOf("")
        private set

    fun updateName(value: String) {
        name = value
    }

    fun updatePhone(value: String) {
        phone = value
    }

    var errorMessage by mutableStateOf("")
        private set

    fun addContact() {
        if (name.isBlank() || phone.isBlank()) {
            errorMessage = "Fill in all fields"
            return
        }
        contactRepository.addContact(Contact(name, phone))
        name = ""
        phone = ""
        errorMessage = ""
    }

    fun deleteContact(contact: Contact) {
        contactRepository.deleteContact(contact)
    }
}
