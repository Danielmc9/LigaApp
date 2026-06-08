package com.example.ligaapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.ligaapp.data.model.PartidoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PartidoDao {

    // Traemos todos los partidos de un usuario específico
    @Query("SELECT * FROM partidos WHERE userId = :userId")
    fun getPartidosByUser(userId: Long): Flow<List<PartidoEntity>>

    // Guardamos un partido nuevo
    @Insert
    suspend fun insert(partido: PartidoEntity)

    // Borramos un partido
    @Delete
    suspend fun delete(partido: PartidoEntity)
}