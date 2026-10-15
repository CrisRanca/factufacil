package com.example.factufacil.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.factufacil.model.Cliente

// Define la base de datos Room con la entidad Cliente, y el DAO Repository
@Database(entities = [Cliente::class], version = 2, exportSchema = false)
// Clase abstracta que representa la base de datos de la aplicación
abstract class AppDatabase : RoomDatabase() {
    // Método abstracto para obtener el DAO que proporciona acceso a las operaciones de la base de datos
    abstract fun clientDao(): Repository

    // Implementación del patrón Singleton para asegurar que solo exista una instancia de la base de datos
    companion object {
        // Volatile garantiza que los cambios a INSTANCE sean visibles para todos los hilos
        @Volatile
        // Variable que almacena la instancia de la base de datos
        private var INSTANCE: AppDatabase? = null

        // Método para obtener la instancia de la base de datos, creando una nueva si no existe
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "factufacil_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}