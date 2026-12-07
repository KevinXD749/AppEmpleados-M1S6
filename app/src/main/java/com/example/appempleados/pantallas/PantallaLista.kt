package com.example.appempleados.pantallas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.appempleados.modelo.Empleado

// Autor: Kevin Anrango ^^
// Fecha: 06/12/2026
// Descripción: Listado dinámico con LazyColumn, filtro por nombre/departamento y confirmación al eliminar.

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    empleados: List<Empleado>,
    textoBusqueda: String,
    onBusquedaChange: (String) -> Unit,
    onIrARegistro: () -> Unit,
    onIrADetalle: (Int) -> Unit,
    onIrAEditar: (Int) -> Unit,
    onEliminarEmpleado: (Int) -> Unit
) {
    var empleadoAEliminar by remember { mutableStateOf<Empleado?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de Empleados (${empleados.size})") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onIrARegistro) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Registrar nuevo empleado"
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = onBusquedaChange,
                label = { Text("Buscar por nombre o departamento") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Buscar empleado")
                },
                trailingIcon = {
                    if (textoBusqueda.isNotEmpty()) {
                        IconButton(onClick = { onBusquedaChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Limpiar búsqueda")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            if (empleados.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No se encontraron empleados registrados ^^",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(empleados, key = { it.id }) { empleado ->
                        TarjetaEmpleado(
                            empleado = empleado,
                            onConsultar = { onIrADetalle(empleado.id) },
                            onEditar = { onIrAEditar(empleado.id) },
                            onSolicitarEliminar = { empleadoAEliminar = empleado }
                        )
                    }
                }
            }
        }

        empleadoAEliminar?.let { emp ->
            AlertDialog(
                onDismissRequest = { empleadoAEliminar = null },
                title = { Text("Confirmar eliminación") },
                text = { Text("¿Deseas eliminar a ${emp.nombres} ${emp.apellidos} del registro?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onEliminarEmpleado(emp.id)
                            empleadoAEliminar = null
                        }
                    ) {
                        Text("Eliminar", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { empleadoAEliminar = null }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun TarjetaEmpleado(
    empleado: Empleado,
    onConsultar: () -> Unit,
    onEditar: () -> Unit,
    onSolicitarEliminar: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onConsultar() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${empleado.nombres} ${empleado.apellidos}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${empleado.cargo} · ${empleado.departamento}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Cédula: ${empleado.cedula} | $${String.format("%.2f", empleado.salario)}",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Row {
                IconButton(onClick = onConsultar) {
                    Icon(Icons.Default.Info, contentDescription = "Ver detalle")
                }
                IconButton(onClick = onEditar) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar empleado")
                }
                IconButton(onClick = onSolicitarEliminar) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar empleado",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
