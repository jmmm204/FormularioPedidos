package com.example.formulariopedidos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.formulariopedidos.ui.screen.FormularioScreen
import com.example.formulariopedidos.ui.theme.FormularioPedidosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormularioPedidosTheme {
                FormularioScreen()
            }
        }
    }
}