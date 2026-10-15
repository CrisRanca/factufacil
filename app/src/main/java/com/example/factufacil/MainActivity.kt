package com.example.factufacil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.factufacil.ui.navegation.AppNavigation
import com.example.factufacil.ui.theme.FactufacilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FactufacilTheme {
                AppNavigation()
            }
        }
    }
}
