package com.example.macrocount.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.macrocount.data.Alimento
import com.example.macrocount.repository.AlimentoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Totales del día, calculados a partir de lo que vas seleccionando. */
data class ResumenMacros(
    val proteinas: Double = 0.0,
    val carbohidratos: Double = 0.0,
    val grasas: Double = 0.0,
    val calorias: Double = 0.0,
    val porciones: Int = 0
)

class HomeViewModel(private val repository: AlimentoRepository) : ViewModel() {

    /** Lista de alimentos guardados en el teléfono (Room). */
    val alimentos: StateFlow<List<Alimento>> = repository.alimentos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    val filteredAlimentos: StateFlow<List<Alimento>> = combine(alimentos, _searchQuery) { lista, query ->
        if (query.isBlank()) {
            lista
        } else {
            lista.filter { it.nombre.contains(query, ignoreCase = true) }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Cuántas porciones de cada alimento llevas hoy (id del alimento -> cantidad).
     * Se guarda SOLO en memoria: no va a la base de datos. Si cierras la app del todo, se reinicia.
     */
    private val _cantidades = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val cantidades: StateFlow<Map<Int, Int>> = _cantidades.asStateFlow()

    val resumen: StateFlow<ResumenMacros> = combine(alimentos, _cantidades) { lista, cantidades ->
        var p = 0.0
        var c = 0.0
        var g = 0.0
        var kcal = 0.0
        var porciones = 0
        for (alimento in lista) {
            val n = cantidades[alimento.id] ?: 0
            if (n > 0) {
                p += alimento.proteinas * n
                c += alimento.carbohidratos * n
                g += alimento.grasas * n
                kcal += alimento.calorias * n
                porciones += n
            }
        }
        ResumenMacros(p, c, g, kcal, porciones)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ResumenMacros())

    fun sumar(id: Int) {
        _cantidades.update { it + (id to ((it[id] ?: 0) + 1)) }
    }

    fun restar(id: Int) {
        _cantidades.update { actual ->
            val nueva = (actual[id] ?: 0) - 1
            if (nueva <= 0) actual - id else actual + (id to nueva)
        }
    }

    fun reiniciarDia() {
        _cantidades.value = emptyMap()
    }

    fun guardarAlimento(alimento: Alimento) {
        viewModelScope.launch { repository.guardar(alimento) }
    }

    fun toggleFavorito(alimento: Alimento) {
        viewModelScope.launch {
            repository.guardar(alimento.copy(favorito = !alimento.favorito))
        }
    }

    fun eliminarAlimento(alimento: Alimento) {
        viewModelScope.launch {
            repository.eliminar(alimento)
            _cantidades.update { it - alimento.id }
        }
    }
}
