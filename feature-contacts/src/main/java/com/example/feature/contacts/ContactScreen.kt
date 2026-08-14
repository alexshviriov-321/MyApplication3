package com.example.feature.contacts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun ContactScreen(navController: NavController, modifier: Modifier = Modifier) {
    val contactViewModel: ContactViewModel = hiltViewModel()
    val contacts by contactViewModel.contacts.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        contactViewModel.loadWeather()
    }
    Column (
        modifier = modifier.fillMaxSize(),
        )
    {
        Text(text = "Amount of contacts is ${contacts.size}",
            modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp),
            textAlign = TextAlign.Center
        )
        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Searching by name") },
                modifier = Modifier.fillMaxWidth()
            )
            if (contactViewModel.temperature != null) {
                Text("Temperature: ${contactViewModel.temperature}°C")
            } else if (contactViewModel.weatherError.isNotBlank()) {
                Text(contactViewModel.weatherError, color = Color.Red)
            } else {
                Text("Uploading weather...")
            }
            Text(text = "Add contact")
            TextField(
                value = contactViewModel.name,
                onValueChange = { contactViewModel.updateName(it) }
            )
            TextField(
                value = contactViewModel.phone,
                onValueChange = { contactViewModel.updatePhone(it) }
            )
            Button(
                onClick = { contactViewModel.addContact()
                }
            ) {
                Text("Add contact")
            }

            if (contactViewModel.errorMessage.isNotBlank()) {
                Text(
                    text = contactViewModel.errorMessage,
                    color = Color.Red
                )
            }
            contacts
                .filter { contact ->
                contact.name.contains(searchQuery, ignoreCase = true)
            }
                .forEach { contact ->
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("detail/${contact.name}/${contact.phone}")
                        }
                ){
                    Text(text = "${contact.name} — ${contact.phone}",
                        modifier = Modifier.weight(1f))

                    Button(onClick = { contactViewModel.deleteContact(contact) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }


}