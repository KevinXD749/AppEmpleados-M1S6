package com.example.appempleados.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.appempleados.logica.EmpleadoViewModel

//Grace Jara :)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRegistro(
    viewModel: EmpleadoViewModel,
    empleadoId: Int? = null,
    volver: () -> Unit
) {

    val empleado = if (empleadoId != null) {
        viewModel.buscarEmpleado(empleadoId)
    } else {
        null
    }


    var nombres by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.nombres ?: "")
    }

    var apellidos by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.apellidos ?: "")
    }

    var cedula by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.cedula ?: "")
    }

    var cargo by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.cargo ?: "")
    }

    var departamento by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.departamento ?: "")
    }

    var correo by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.correo ?: "")
    }

    var telefono by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.telefono ?: "")
    }

    var salario by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.salario?.toString() ?: "")
    }

    var fechaIngreso by rememberSaveable(empleadoId) {
        mutableStateOf(empleado?.fechaIngreso ?: "")
    }

    var mensaje by rememberSaveable(empleadoId) {
        mutableStateOf("")
    }

    var registroCorrecto by rememberSaveable(empleadoId) {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {

            TopAppBar(
                title = {
                    Text(
                        if (empleadoId == null) {
                            "Registrar empleado"
                        } else {
                            "Editar empleado"
                        }
                    )
                },
                navigationIcon = {
                    TextButton(onClick = volver) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { espacio ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(espacio)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Datos personales",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = nombres,
                onValueChange = { nombres = it },
                label = { Text("Nombres") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = apellidos,
                onValueChange = { apellidos = it },
                label = { Text("Apellidos") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = cedula,
                onValueChange = { cedula = it },
                label = { Text("Cédula") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            Text(
                text = "Información de contacto",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            Text(
                text = "Información laboral",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = cargo,
                onValueChange = { cargo = it },
                label = { Text("Cargo") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = departamento,
                onValueChange = { departamento = it },
                label = { Text("Departamento") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = salario,
                onValueChange = { salario = it },
                label = { Text("Salario") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = fechaIngreso,
                onValueChange = { fechaIngreso = it },
                label = { Text("Fecha de ingreso") },
                placeholder = { Text("DD/MM/AAAA") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {

                    // Envía los datos al ViewModel :)
                    val resultado = viewModel.guardarEmpleado(
                        empleadoId,
                        nombres,
                        apellidos,
                        cedula,
                        cargo,
                        departamento,
                        correo,
                        telefono,
                        salario,
                        fechaIngreso
                    )

                    if (resultado == null) {

                        registroCorrecto = true

                        mensaje = if (empleadoId == null) {
                            "Empleado registrado correctamente"
                        } else {
                            "Empleado actualizado correctamente"
                        }

                        if (empleadoId == null) {
                            nombres = ""
                            apellidos = ""
                            cedula = ""
                            cargo = ""
                            departamento = ""
                            correo = ""
                            telefono = ""
                            salario = ""
                            fechaIngreso = ""
                        }

                    } else {

                        registroCorrecto = false
                        mensaje = resultado
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {

                Text(
                    if (empleadoId == null) {
                        "Registrar empleado"
                    } else {
                        "Guardar cambios"
                    }
                )
            }

            if (mensaje.isNotBlank()) {

                Text(
                    text = mensaje,
                    color = if (registroCorrecto) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.error
                    }
                )
            }

            OutlinedButton(
                onClick = volver,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text("Regresar al listado")
            }
        }
    }
}