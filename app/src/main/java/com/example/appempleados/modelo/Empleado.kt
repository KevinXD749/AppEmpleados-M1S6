package com.example.appempleados.modelo

//Grace Jara :)

data class Empleado(
    val id: Int,
    val nombres: String,
    val apellidos: String,
    val cedula: String,
    val cargo: String,
    val departamento: String,
    val correo: String,
    val telefono: String,
    val salario: Double,
    val fechaIngreso: String
)