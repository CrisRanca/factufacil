package com.example.factufacil.ui.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.factufacil.data.AppDatabase
import com.example.factufacil.model.Cliente
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

//VIEWMODEL
class ClientViewModel(application: Application) : AndroidViewModel(application) {

    // Acceso al DAO de la base de datos para realizar operaciones CRUD y consultas
    private val dao = AppDatabase.getDatabase(application).clientDao()

    // Flujos de datos que representan la lista de clientes y facturas, obtenidos del DAO
    val clientes: StateFlow<List<Cliente>> =
        dao.getClientes().stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    //FUNCIONES
    // Función para agregar un nuevo cliente a la base de datos
    fun agregarCliente(cliente: Cliente) {
        viewModelScope.launch {
            dao.insertCliente(cliente)
        }
    }

    // Función para actualizar un cliente existente en la base de datos
    fun actualizarCliente(cliente: Cliente) {
        viewModelScope.launch {
            dao.updateCliente(cliente)
        }
    }

    // Función para eliminar un cliente de la base de datos
    fun eliminarCliente(cif: String) {
        viewModelScope.launch {
            dao.deleteCliente(cif)
        }
    }

    // Función para obtener un cliente por su NIF, devolviendo null si no se encuentra
    fun getClienteByNif(cif: String): Cliente? {
        return clientes.value.find { it.cif == cif }
    }

    // Función para obtener un cliente por su NIF, devolviendo un cliente en blanco si no se encuentra
    fun getClienteByNifOrBlack(cif: String): Cliente {
        val foundClient = getClienteByNif(cif)
        if(foundClient != null){
            return foundClient
        }else{
            return Cliente()
        }
    }
}