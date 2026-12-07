package com.example.appempleados.logica

import android.util.Patterns
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.appempleados.datos.RepositorioEmpleados
import com.example.appempleados.modelo.Empleado

//Grace Jara :)

class EmpleadoViewModel : ViewModel() {

    private val repositorio = RepositorioEmpleados()


    var empleados by mutableStateOf<List<Empleado>>(emptyList())
        private set

    fun buscarEmpleado(id: Int): Empleado? {
        return repositorio.buscarPorId(id)
    }

    fun guardarEmpleado(
        id: Int?,
        nombres: String,
        apellidos: String,
        cedula: String,
        cargo: String,
        departamento: String,
        correo: String,
        telefono: String,
        salarioTexto: String,
        fechaIngreso: String
    ): String? {

        // Validación de campos obligatorios:)
        if (
            nombres.isBlank() ||
            apellidos.isBlank() ||
            cedula.isBlank() ||
            cargo.isBlank() ||
            departamento.isBlank() ||
            correo.isBlank() ||
            telefono.isBlank() ||
            salarioTexto.isBlank() ||
            fechaIngreso.isBlank()
        ) {
            return "Todos los campos son obligatorios"
        }


        if (cedula.trim().length != 10 ||
            !cedula.trim().all { it in '0'..'9' }
        ) {
            return "La cédula debe contener 10 dígitos"
        }


        if (!Patterns.EMAIL_ADDRESS.matcher(
                correo.trim()
            ).matches()
        ) {
            return "Ingrese un correo electrónico válido"
        }


        val salario = salarioTexto.trim()
            .replace(',', '.').toDoubleOrNull()

        if (salario == null ||
            !salario.isFinite() || salario <= 0
        ) {
            return "El salario debe ser mayor que cero"
        }

        if (id != null && repositorio.buscarPorId(id) == null) {
            return "Empleado no encontrado"
        }

        val empleado = Empleado(
            id = id ?: repositorio.generarId(),
            nombres = nombres.trim(),
            apellidos = apellidos.trim(),
            cedula = cedula.trim(),
            cargo = cargo.trim(),
            departamento = departamento.trim(),
            correo = correo.trim(),
            telefono = telefono.trim(),
            salario = salario,
            fechaIngreso = fechaIngreso.trim()
        )


        if (id == null) {
            repositorio.agregar(empleado)
        } else {
            repositorio.actualizar(empleado)
        }

        // Actualización del estado de la interfaz :)
        empleados = repositorio.obtenerTodos()

        return null
    }

    fun eliminarEmpleado(id: Int) {
        repositorio.eliminar(id)
        empleados = repositorio.obtenerTodos()
    }

    fun filtrarEmpleados(busqueda: String): List<Empleado> {

        val texto = busqueda.trim()

        return empleados.filter {
            "${it.nombres} ${it.apellidos}".contains(
                texto,
                ignoreCase = true
            ) ||
                    it.departamento.contains(
                        texto,
                        ignoreCase = true
                    )
        }
    }
}