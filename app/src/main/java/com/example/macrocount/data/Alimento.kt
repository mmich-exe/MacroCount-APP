package com.example.macrocount.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Un alimento que consumes seguido. Los valores son POR PORCIÓN
 * (la porción la defines tú: "1 unidad", "100 g", "1 taza", etc.).
 */
@Entity(tableName = "alimentos")
data class Alimento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val porcion: String,
    val proteinas: Double,
    val carbohidratos: Double,
    val grasas: Double,
    val calorias: Double,
    val favorito: Boolean = false
) {
    companion object {
        /** Calorías aproximadas: 4 kcal por g de proteína y carbohidrato, 9 kcal por g de grasa. */
        fun estimarCalorias(proteinas: Double, carbohidratos: Double, grasas: Double): Double =
            proteinas * 4 + carbohidratos * 4 + grasas * 9
    }
}
