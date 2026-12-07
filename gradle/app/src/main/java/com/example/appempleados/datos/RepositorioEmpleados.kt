//Grace Jara :)

package com.example.appempleados.datos

import com.example.appempleados.modelo.Empleado

class RepositorioEmpleados {

    // Almacenamiento temporal de los empleados :)
    private val empleados = mutableListOf<Empleado>()

    private var siguienteId = 1

    fun generarId(): Int {
        val id = siguienteId
        siguienteId++
        return id
    }

    // CREATE: registrar un empleado :)
    fun agregar(empleado: Empleado) {
        empleados.add(empleado)
    }

    // READ: consultar todos los empleados :)
    fun obtenerTodos(): List<Empleado> {
        return empleados.toList()
    }

    // Buscar un empleado mediante su identificador:)
    fun buscarPorId(id: Int): Empleado? {
        return empleados.find { it.id == id }
    }

    // UPDATE: modificar un empleado :)
    fun actualizar(empleado: Empleado) {

        val posicion = empleados.indexOfFirst {
            it.id == empleado.id
        }

        if (posicion != -1) {
            empleados[posicion] = empleado
        }
    }

    // DELETE: eliminar un empleado :)
    fun eliminar(id: Int) {
        empleados.removeAll { it.id == id }
    }
}