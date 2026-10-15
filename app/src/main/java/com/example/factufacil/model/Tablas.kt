package com.example.factufacil.model

import androidx.room.Entity
import androidx.room.PrimaryKey

//Crea la base de datos con las tablas de Clientes y Facturas

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey val cif: String = "",
    val nombre: String = "",
    val domicilio: String = "",
    val provincia: String = "",
    val codpostal: String = "",
    val extra: String = ""
)