package com.example.formulariopedidos.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.size
import kotlinx.coroutines.delay

@Composable
fun FormularioScreen() {

    var nombre by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var producto by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var notas by remember { mutableStateOf("") }

    val snackBarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val scrollSState = rememberScrollState()
    var cargando by remember {mutableStateOf(false)}

    /* Los errores saltaran unicamente si el campo no esta vacio y el
    requerimiento minimo no se cumple */
    val nombreError = nombre.isNotBlank() && nombre.length < 3
    val telefonoError = telefono.isNotBlank() && telefono.length < 8

    /* Como direccion no tiene un minimo de letras requerido, sino que la condicion es
    que no este vacia, direccionError va a ser siempre falso */
    val direccionError = false
    val cantidadError = cantidad.isNotBlank() && (cantidad.toIntOrNull() ?: 0) <= 0

    val formularioValido = nombre.length >= 3 && telefono.length >= 8
            && direccion.isNotBlank() && (cantidad.toIntOrNull() ?: 0) > 0

    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) }
    )
    { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(17.dp)
                .verticalScroll(scrollSState),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "FORMULARIO DE PEDIDOS",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre:") },
                isError = nombreError,
                supportingText = {
                    if (nombreError) {
                        Text("Ingrese un nombre con al menos 3 caracteres.")
                    }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono:") },
                isError = telefonoError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                supportingText = {
                    if (telefonoError) {
                        Text("Ingrese un teléfono de al menos 8 dígitos.")
                    }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección:") },
                isError = direccionError,
                supportingText = {
                    if (direccionError) {
                        Text("Ingrese una dirección.")
                    }
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = producto,
                onValueChange = { producto = it },
                label = { Text("Producto:") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad:") },
                isError = cantidadError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                supportingText = {
                    if (cantidadError) {
                        Text("Ingrese una cantidad mayor a 0.")
                    }
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas:") }

            )

            Spacer(modifier = Modifier.height(10.dp))

            Row {
                Button(
                    enabled = !cargando && formularioValido,
                    onClick = {
                            scope.launch {
                                cargando = true
                                delay(2000)
                                cargando = false
                                snackBarHostState.showSnackbar("Pedido realizado con éxito.")
                            }

                            nombre = ""
                            telefono = ""
                            direccion = ""
                            producto = ""
                            cantidad = ""
                            notas = ""

                    }
                ) {
                    if(cargando){
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Enviando...")
                    }else {
                        Text("Enviar")
                    }
                }
                Spacer(modifier = Modifier.width(20.dp))

                Button(onClick = {
                    nombre = ""
                    telefono = ""
                    direccion = ""
                    producto = ""
                    cantidad = ""
                    notas = ""
                }) {
                    Text("Vaciar")
                }
            }
        }
    }
}