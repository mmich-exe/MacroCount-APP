package com.example.macrocount.repository

import com.example.macrocount.data.Alimento
import com.example.macrocount.data.AlimentoDao
import kotlinx.coroutines.flow.Flow

class AlimentoRepository(private val dao: AlimentoDao) {

    val alimentos: Flow<List<Alimento>> = dao.observarTodos()

    suspend fun guardar(alimento: Alimento) {
        if (alimento.id == 0) dao.insertar(alimento) else dao.actualizar(alimento)
    }

    suspend fun eliminar(alimento: Alimento) = dao.eliminar(alimento)
}
