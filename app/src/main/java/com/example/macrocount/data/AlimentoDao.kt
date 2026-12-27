package com.example.macrocount.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AlimentoDao {

    @Query("SELECT * FROM alimentos ORDER BY favorito DESC, nombre COLLATE NOCASE ASC")
    fun observarTodos(): Flow<List<Alimento>>

    @Insert
    suspend fun insertar(alimento: Alimento)

    @Update
    suspend fun actualizar(alimento: Alimento)

    @Delete
    suspend fun eliminar(alimento: Alimento)
}
