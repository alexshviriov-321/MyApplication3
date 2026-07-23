package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Contact

class ContactViewModel : ViewModel() {

    val contacts = mutableStateListOf<Contact>()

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
    // логика добавления ТОЖЕ здесь
    fun addContact() {

        if (name.isBlank() || phone.isBlank()) {
            errorMessage = "Fill in all fields"
            return
        }
        contacts.add(Contact(name, phone))
        name = ""
        phone = ""
        errorMessage = ""
    }

    fun deleteContact(contact: Contact) {
        contacts.remove(contact)
    }
}