package com.example.ligaapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ligaapp.data.database.AppDatabase
import com.example.ligaapp.data.model.PartidoEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PartidoViewModel(application: Application) : AndroidViewModel(application) {


    private val partidoDao = AppDatabase.getDatabase(application).partidoDao()


    private val _partidos = MutableStateFlow<List<PartidoEntity>>(emptyList())
    val partidos: StateFlow<List<PartidoEntity>> = _partidos

    fun loadPartidos(userId: Long) {
        viewModelScope.launch {
            partidoDao.getPartidosByUser(userId).collect {
                _partidos.value = it
            }
        }
    }

    fun addPartido(userId: Long, jornada: String, equipos: String, lugarHora: String, resultado: String) {
        viewModelScope.launch {
            partidoDao.insert(
                PartidoEntity(
                    userId = userId,
                    jornada = jornada,
                    equipos = equipos,
                    lugarHora = lugarHora,
                    resultado = resultado
                )
            )
        }
    }


    fun deletePartido(partido: PartidoEntity) {
        viewModelScope.launch {
            partidoDao.delete(partido)
        }
    }
}