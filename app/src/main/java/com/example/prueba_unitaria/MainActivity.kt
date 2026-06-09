package com.example.prueba_unitaria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.prueba_unitaria.ui.theme.Prueba_UnitariaTheme
import com.example.prueba_unitaria.ui.theme.PantallaCalculadora
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prueba_UnitariaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    PantallaCalculadora(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}