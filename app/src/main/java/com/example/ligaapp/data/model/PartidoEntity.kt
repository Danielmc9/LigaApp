package com.example.ligaapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "partidos")
data class PartidoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Long,
    val jornada: String,
    val equipos: String,
    val lugarHora: String,
    val resultado: String
)