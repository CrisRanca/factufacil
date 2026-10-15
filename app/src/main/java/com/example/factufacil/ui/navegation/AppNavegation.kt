package com.example.factufacil.ui.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.factufacil.ui.screens.EdicionClientes
import com.example.factufacil.ui.screens.Inicio
import com.example.factufacil.ui.screens.Listado
import com.example.factufacil.ui.screens.Facturacion
import com.example.factufacil.ui.viewModel.ClientViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.factufacil.model.Cliente

@Composable
fun AppNavigation() {

    // Variables
    val navController = rememberNavController()
    val vm: ClientViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        //Vamos desde la pantalla de bienvenida hasta el mainScreen
        composable("inicio") {
            Inicio(
                onEdit ={ navController.navigate("listado")},
                onFAl = {navController.navigate("factura?tipo=alquiler") },
                onFVes = { navController.navigate("factura?tipo=vestuario") }
            )
        }

        composable("listado") {
            Listado(
                vm = vm,
                onBack = { navController.popBackStack() },
                onCard = { cif -> navController.navigate("edit/$cif") },
                onAdd = { navController.navigate("edit") })
        }

        composable("edit") {
            EdicionClientes(
                vm=vm,
                cliente = Cliente(),
                onBack = { navController.popBackStack() }
            )
        }

        composable("edit/{nifCliente}") { backStackEntry ->
            // Obtenemos el ID del hábito de los argumentos de la ruta. Si no se proporciona un ID, se asigna una cadena vacía.
            val nifCliente = backStackEntry.arguments?.getString("nifCliente") ?: ""
            // Creamos una variable cliente que se inicializa con un objeto Cliente vacío.
            //val cliente = Cliente()
            val cliente = vm.getClienteByNifOrBlack(nifCliente)

            // Navegamos a la pantalla de edición de hábitos,
            // pasando el ViewModel, el hábito a editar,
            // y las funciones para manejar las acciones de volver, guardar/eliminar, y ver estadísticas.
            EdicionClientes(
                vm = vm,
                cliente = cliente,
                onBack = { navController.popBackStack() }
                //onSaveDelete={navController.navigate("inicio")}
            )
        }

        composable(
            route = "factura?tipo={tipo}",
            arguments = listOf(navArgument("tipo") { type = NavType.StringType })
        ) { backStackEntry ->
            val tipo = backStackEntry.arguments?.getString("tipo") ?: "alquiler"
            Facturacion(
                vm = vm,
                esFVes = (tipo == "vestuario"),
                onBack = { navController.popBackStack() }
            )
        }

    }
}