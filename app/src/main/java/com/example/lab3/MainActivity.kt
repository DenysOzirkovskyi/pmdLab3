package com.example.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import data.Destination
import screens.DestinationListScreen
import screens.DestinationDetailScreen
import com.example.lab3.ui.theme.Lab3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab3Theme {
                var selectedDestination by remember { mutableStateOf<Destination?>(null) }

                val destinations = listOf(
                    Destination(1, "Київ", "Столиця України, відома своїми історичними пам’ятками.", R.drawable.kyiv),
                    Destination(2, "Львів", "Місто кави, архітектури та культури.", R.drawable.lviv),
                    Destination(3, "Одеса", "Морське місто з атмосферою гумору і пляжів.", R.drawable.odessa)
                )

                if (selectedDestination == null) {
                    DestinationListScreen(destinations) { selectedDestination = it }
                } else {
                    DestinationDetailScreen(selectedDestination!!) { selectedDestination = null }
                }
            }
        }
    }
}