package com.example.appempleados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import com.example.appempleados.logica.EmpleadoViewModel
import com.example.appempleados.pantallas.PantallaRegistro

//Grace Jara :)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewModel compartido entre las pantallas :)
        val viewModel = ViewModelProvider(this)
            .get(EmpleadoViewModel::class.java)

        setContent {

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF244C80),
                    onPrimary = Color.White,
                    secondary = Color(0xFF52758C),
                    background = Color(0xFFF5F8FC),
                    onBackground = Color(0xFF20354C),
                    surface = Color.White,
                    onSurface = Color(0xFF20354C),
                    error = Color(0xFFB00020)
                )
            ) {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaRegistro(
                        viewModel = viewModel,
                        empleadoId = null,
                        volver = {}
                    )
                }
            }
        }
    }
}