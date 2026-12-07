# App de Empleados — Gestión de Personal (M1 · S6)

Aplicación móvil nativa desarrollada en **Kotlin** y **Jetpack Compose (Material 3)** para la gestión integral de empleados de una organización, permitiendo registrar, consultar, buscar, editar y eliminar colaboradores en memoria.

## Funcionalidades principales
- **Listado dinámico (`LazyColumn`):** Visualización en tarjetas (`Card`) con búsqueda en tiempo real por nombre o departamento y acciones rápidas.
- **Registro y edición (`PantallaRegistro`):** Formulario unificado con validaciones de campos obligatorios, cédula ecuatoriana de 10 dígitos, formato de correo electrónico y salario numérico mayor a 0.
- **Detalle del empleado (`PantallaDetalle`):** Ficha completa con los 9 atributos del colaborador, edición directa y eliminación con diálogo de confirmación.
- **Navegación tipada (`Navigation Compose`):** Control de rutas (`Lista`, `Detalle/{empleadoId}`, `Registro?empleadoId={empleadoId}`) y manejo limpio del historial de pantallas.

## Estructura del proyecto
```text
ec.edu.uti.appempleados/
├── modelo/Empleado.kt
├── datos/RepositorioEmpleados.kt
├── logica/EmpleadoViewModel.kt
├── navegacion/Navegacion.kt
├── pantallas/
│   ├── PantallaLista.kt
│   ├── PantallaRegistro.kt
│   └── PantallaDetalle.kt
└── MainActivity.kt
