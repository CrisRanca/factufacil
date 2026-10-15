package com.example.factufacil.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.factufacil.model.Cliente
import kotlinx.coroutines.flow.Flow

// Interfaz DAO para acceder a la base de datos
@Dao
// Define las operaciones de acceso a datos para las entidades Habito y Seguimiento
interface Repository {

    // Consulta para obtener todos los hábitos almacenados en la base de datos,
    // devolviendo un Flow que emite listas de Cliente
    @Query("SELECT * FROM clientes")
    fun getClientes(): Flow<List<Cliente>>

    // Inserta un nuevo cliente en la base de datos, reemplazando cualquier entrada existente con el mismo NIF
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCliente(cliente: Cliente)

    // Actualiza un cliente existente en la base de datos
    @Update
    suspend fun updateCliente(cliente: Cliente)

    // Elimina un cliente de la base de datos según su NIF
    @Query("DELETE FROM clientes WHERE cif = :nif")
    suspend fun deleteCliente(nif: String)

}