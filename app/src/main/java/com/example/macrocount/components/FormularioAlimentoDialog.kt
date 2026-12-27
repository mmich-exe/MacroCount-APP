package com.example.macrocount.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.macrocount.data.Alimento
import com.example.macrocount.utils.formato

/** Convierte el texto a número. Vacío = 0. Acepta coma o punto. Devuelve null si no es válido. */
private fun String.aMacro(): Double? {
    if (isBlank()) return 0.0
    val numero = trim().replace(',', '.').toDoubleOrNull() ?: return null
    return if (numero.isFinite() && numero >= 0) numero else null
}

/**
 * Formulario para crear un alimento (alimento == null) o editar uno existente.
 * Los datos se guardan en la base de datos local del teléfono.
 */
@Composable
fun FormularioAlimentoDialog(
    alimento: Alimento?,
    onDismiss: () -> Unit,
    onGuardar: (Alimento) -> Unit,
    onEliminar: (Alimento) -> Unit
) {
    var nombre by remember(alimento) { mutableStateOf(alimento?.nombre ?: "") }
    var porcion by remember(alimento) { mutableStateOf(alimento?.porcion ?: "") }
    var proteinas by remember(alimento) { mutableStateOf(alimento?.proteinas?.formato() ?: "") }
    var carbos by remember(alimento) { mutableStateOf(alimento?.carbohidratos?.formato() ?: "") }
    var grasas by remember(alimento) { mutableStateOf(alimento?.grasas?.formato() ?: "") }
    var caloriasTexto by remember(alimento) { mutableStateOf(alimento?.calorias?.formato() ?: "") }
    var intentoGuardar by remember(alimento) { mutableStateOf(false) }
    var confirmarEliminar by remember(alimento) { mutableStateOf(false) }

    val p = proteinas.aMacro()
    val c = carbos.aMacro()
    val g = grasas.aMacro()
    val kcalEstimadas = Alimento.estimarCalorias(p ?: 0.0, c ?: 0.0, g ?: 0.0)
    // Si el campo de calorías está vacío, se usan las estimadas con los macros.
    val kcalIngresadas = if (caloriasTexto.isBlank()) null else caloriasTexto.aMacro()
    val kcalInvalidas = caloriasTexto.isNotBlank() && kcalIngresadas == null

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (alimento == null) "Nuevo alimento" else "Editar alimento") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre (Ej: Huevo cocido)") },
                    singleLine = true,
                    isError = intentoGuardar && nombre.isBlank(),
                    supportingText = {
                        if (intentoGuardar && nombre.isBlank()) Text("Escribe un nombre")
                    },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = porcion,
                    onValueChange = { porcion = it },
                    label = { Text("Porción (Ej: 1 unidad, 100 g)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    text = "Macros por porción:",
                    style = MaterialTheme.typography.labelLarge
                )
                CampoMacro("Proteínas (g)", proteinas, p == null) { proteinas = it }
                CampoMacro("Carbohidratos (g)", carbos, c == null) { carbos = it }
                CampoMacro("Grasas (g)", grasas, g == null) { grasas = it }
                OutlinedTextField(
                    value = caloriasTexto,
                    onValueChange = { caloriasTexto = it },
                    label = { Text("Calorías (kcal)") },
                    singleLine = true,
                    isError = kcalInvalidas,
                    supportingText = {
                        if (kcalInvalidas) Text("Número no válido")
                        else Text("Si lo dejas vacío se calcula con los macros (≈ ${kcalEstimadas.formato()} kcal)")
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )
                if (alimento != null) {
                    TextButton(onClick = { confirmarEliminar = true }) {
                        Text("Eliminar alimento", color = MaterialTheme.colorScheme.error)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                intentoGuardar = true
                if (nombre.isBlank() || p == null || c == null || g == null || kcalInvalidas) return@TextButton
                onGuardar(
                    Alimento(
                        id = alimento?.id ?: 0,
                        nombre = nombre.trim(),
                        porcion = porcion.trim().ifBlank { "1 porción" },
                        proteinas = p,
                        carbohidratos = c,
                        grasas = g,
                        calorias = kcalIngresadas ?: Alimento.estimarCalorias(p, c, g)
                    )
                )
                onDismiss()
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )

    if (confirmarEliminar && alimento != null) {
        AlertDialog(
            onDismissRequest = { confirmarEliminar = false },
            title = { Text("¿Eliminar alimento?") },
            text = { Text("Se borrará \"${alimento.nombre}\" de tu lista.") },
            confirmButton = {
                TextButton(onClick = {
                    onEliminar(alimento)
                    confirmarEliminar = false
                    onDismiss()
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { confirmarEliminar = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun CampoMacro(
    etiqueta: String,
    valor: String,
    esInvalido: Boolean,
    onCambio: (String) -> Unit
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        label = { Text(etiqueta) },
        singleLine = true,
        isError = esInvalido,
        supportingText = { if (esInvalido) Text("Número no válido") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.fillMaxWidth()
    )
}
