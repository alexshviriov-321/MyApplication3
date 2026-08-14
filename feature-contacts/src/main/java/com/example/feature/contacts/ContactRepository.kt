package com.example.feature.contacts

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

interface ContactRepository {
    val contacts: StateFlow<List<Contact>>
    fun addContact(contact: Contact)
    fun deleteContact(contact: Contact)
}

@Singleton
class ContactRepositoryImpl @Inject constructor() : ContactRepository {

    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    override val contacts: StateFlow<List<Contact>> = _contacts.asStateFlow()

    override fun addContact(contact: Contact) {
        _contacts.value = _contacts.value + contact
    }

    override fun deleteContact(contact: Contact) {
        _contacts.value = _contacts.value - contact
    }
}
