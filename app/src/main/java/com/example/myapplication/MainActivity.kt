package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// в MainActivity.kt
import com.example.myapplication.ui.screen.ContactScreen

// в ContactScreen.kt
import com.example.myapplication.model.Contact
import com.example.myapplication.ui.screen.DetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()      // 1. создаём "пульт"

                NavHost(
                    navController = navController,               // 2. контейнер экранов
                    startDestination = "list"                    // 3. с какого экрана начать
                ) {
                    composable("list") {                         // 4. экран со списком
                        ContactScreen(navController = navController)
                    }
                    composable("detail/{name}/{phone}") {  backStackEntry ->
                        val name = backStackEntry.arguments?.getString("name") ?: ""
                        val phone = backStackEntry.arguments?.getString("phone") ?: ""
                        DetailScreen(
                            navController = navController,
                            name = name,
                            phone = phone
                        )
                    }
                }
            }
        }
    }
}