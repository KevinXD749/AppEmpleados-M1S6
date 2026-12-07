package ec.edu.uti.appempleados.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ec.edu.uti.appempleados.logica.EmpleadoViewModel
import ec.edu.uti.appempleados.pantallas.PantallaDetalle
import ec.edu.uti.appempleados.pantallas.PantallaLista
import ec.edu.uti.appempleados.pantallas.PantallaRegistro

// Autor: Kevin Anrango ^^
// Fecha: 06/12/2026
// Descripción: Configuración de rutas y navegación con paso de argumentos (ID del empleado).

sealed class Rutas(val ruta: String) {
    object Lista : Rutas("lista")
    object Detalle : Rutas("detalle/{empleadoId}") {
        fun crearRuta(empleadoId: Int) = "detalle/$empleadoId"
    }
    object Registro : Rutas("registro?empleadoId={empleadoId}") {
        fun crearRuta(empleadoId: Int = -1) = "registro?empleadoId=$empleadoId"
    }
}

@Composable
fun NavegacionApp(viewModel: EmpleadoViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.Lista.ruta
    ) {
        composable(Rutas.Lista.ruta) {
            PantallaLista(
                empleados = viewModel.empleadosFiltrados,
                textoBusqueda = viewModel.textoBusqueda,
                onBusquedaChange = { viewModel.actualizarBusqueda(it) },
                onIrARegistro = {
                    navController.navigate(Rutas.Registro.crearRuta(-1))
                },
                onIrADetalle = { id ->
                    navController.navigate(Rutas.Detalle.crearRuta(id))
                },
                onIrAEditar = { id ->
                    navController.navigate(Rutas.Registro.crearRuta(id))
                },
                onEliminarEmpleado = { id ->
                    viewModel.eliminarEmpleado(id)
                }
            )
        }

        composable(
            route = Rutas.Detalle.ruta,
            arguments = listOf(navArgument("empleadoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("empleadoId") ?: -1
            val empleado = viewModel.obtenerEmpleadoPorId(id)

            PantallaDetalle(
                empleado = empleado,
                onEditar = { empleadoId ->
                    navController.navigate(Rutas.Registro.crearRuta(empleadoId))
                },
                onEliminar = { empleadoId ->
                    viewModel.eliminarEmpleado(empleadoId)
                    navController.popBackStack()
                },
                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Rutas.Registro.ruta,
            arguments = listOf(
                navArgument("empleadoId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("empleadoId") ?: -1
            PantallaRegistro(
                viewModel = viewModel,
                empleadoId = id,
                onVolver = { navController.popBackStack() }
            )
        }
    }
}
