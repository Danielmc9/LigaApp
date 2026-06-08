package com.example.ligaapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ligaapp.data.dao.PartidoDao
import com.example.ligaapp.data.dao.UserDao
import com.example.ligaapp.data.model.PartidoEntity
import com.example.ligaapp.data.model.User

// 1. Quitamos Mantenimiento de las entidades
@Database(entities = [User::class, PartidoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    // 2. Le cambiamos el nombre a la función
    abstract fun partidoDao(): PartidoDao

    // 3. Borramos el mantenimientoDao() que estaba aquí abajo

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ligaapp_database" // 4. Cambiamos el nombre del archivo interno
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}