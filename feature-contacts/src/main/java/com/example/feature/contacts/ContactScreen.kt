package com.example.feature.contacts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.feature.weather.WeatherViewModel
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun ContactScreen(navController: NavController, modifier: Modifier = Modifier) {
    val contactViewModel: ContactViewModel = viewModel()
    val weatherViewModel: WeatherViewModel = hiltViewModel()
    LaunchedEffect(Unit) {
        weatherViewModel.loadWeather()
    }


    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        if (weatherViewModel.temperature != null) {
            Text("Temperature: ${weatherViewModel.temperature}°C")
        } else if (weatherViewModel.weatherError.isNotBlank()) {
            Text(weatherViewModel.weatherError, color = Color.Red)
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
        contactViewModel.contacts.forEach { contact ->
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