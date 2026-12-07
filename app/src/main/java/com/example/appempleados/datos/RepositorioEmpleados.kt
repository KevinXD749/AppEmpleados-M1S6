//Grace Jara :)

package com.example.appempleados.datos

import com.example.appempleados.modelo.Empleado

class RepositorioEmpleados {

    // Almacenamiento temporal de los empleados :)
    private val empleados = mutableListOf<Empleado>()

    private var siguienteId = 1

    init {
        agregar(
            Empleado(
                id = generarId(),
                nombres = "Carlos Andrés",
                apellidos = "Mendoza Viteri",
                cedula = "1718456321",
                cargo = "Analista Financiero",
                departamento = "Finanzas",
                correo = "carlos.mendoza@empresa.ec",
                telefono = "0991234567",
                salario = 1450.00,
                fechaIngreso = "15/03/2023"
            )
        )
        agregar(
            Empleado(
                id = generarId(),
                nombres = "María Fernanda",
                apellidos = "Salazar Gómez",
                cedula = "1723987456",
                cargo = "Desarrolladora Mobile",
                departamento = "Tecnología",
                correo = "maria.salazar@empresa.ec",
                telefono = "0987654321",
                salario = 1850.00,
                fechaIngreso = "10/01/2024"
            )
        )
        agregar(
            Empleado(
                id = generarId(),
                nombres = "Jorge Luis",
                apellidos = "Paredes Castro",
                cedula = "0912345678",
                cargo = "Coordinador de Talento",
                departamento = "Recursos Humanos",
                correo = "jorge.paredes@empresa.ec",
                telefono = "0998877665",
                salario = 1300.00,
                fechaIngreso = "22/08/2022"
            )
        )
        agregar(
            Empleado(
                id = generarId(),
                nombres = "Valeria Sofía",
                apellidos = "Quintero Ruiz",
                cedula = "1719283746",
                cargo = "Ejecutiva Comercial",
                departamento = "Ventas",
                correo = "valeria.quintero@empresa.ec",
                telefono = "0981122334",
                salario = 1200.00,
                fechaIngreso = "05/06/2024"
            )
        )
        agregar(
            Empleado(
                id = generarId(),
                nombres = "Diego Alejandro",
                apellidos = "Torres Morales",
                cedula = "1804567890",
                cargo = "Supervisor de Logística",
                departamento = "Operaciones",
                correo = "diego.torres@empresa.ec",
                telefono = "0994455667",
                salario = 1550.00,
                fechaIngreso = "12/11/2021"
            )
        )
    }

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
