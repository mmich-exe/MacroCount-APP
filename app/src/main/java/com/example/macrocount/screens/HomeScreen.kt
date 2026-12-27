package com.example.macrocount.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.macrocount.components.AlimentoCard
import com.example.macrocount.components.FormularioAlimentoDialog
import com.example.macrocount.components.ResumenInferior
import com.example.macrocount.data.Alimento
import com.example.macrocount.viewmodel.HomeViewModel

/**
 * Única pantalla de la app:
 *  - Arriba: cards con tus alimentos frecuentes (tocar = sumar una porción).
 *  - Abajo: resumen del día con proteínas, carbohidratos, grasas y calorías.
 *  - Botón "Alimento": agrega un alimento nuevo (se guarda solo en el teléfono).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val alimentos by viewModel.alimentos.collectAsStateWithLifecycle()
    val filteredAlimentos by viewModel.filteredAlimentos.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val cantidades by viewModel.cantidades.collectAsStateWithLifecycle()
    val resumen by viewModel.resumen.collectAsStateWithLifecycle()

    var mostrarFormulario by remember { mutableStateOf(false) }
    var alimentoEnEdicion by remember { mutableStateOf<Alimento?>(null) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("MacroCount", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            ResumenInferior(resumen = resumen, onReiniciar = viewModel::reiniciarDia)
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    alimentoEnEdicion = null
                    mostrarFormulario = true
                },
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Alimento") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (alimentos.isEmpty()) {
                EstadoVacio(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    onAgregar = {
                        alimentoEnEdicion = null
                        mostrarFormulario = true
                    }
                )
            } else {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = viewModel::updateSearchQuery,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    placeholder = { Text("Buscar alimento...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                Icon(Icons.Default.Close, contentDescription = "Limpiar búsqueda")
                            }
                        }
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium
                )

                if (filteredAlimentos.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No se encontraron alimentos para \"$searchQuery\"",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(24.dp)
                        )
                    }
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 88.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Text(
                                text = "Toca un alimento cada vez que lo consumas",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        items(filteredAlimentos, key = { it.id }) { alimento ->
                            AlimentoCard(
                                alimento = alimento,
                                cantidad = cantidades[alimento.id] ?: 0,
                                onSumar = { viewModel.sumar(alimento.id) },
                                onRestar = { viewModel.restar(alimento.id) },
                                onEditar = {
                                    alimentoEnEdicion = alimento
                                    mostrarFormulario = true
                                },
                                onFavoritoClick = { viewModel.toggleFavorito(alimento) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (mostrarFormulario) {
        FormularioAlimentoDialog(
            alimento = alimentoEnEdicion,
            onDismiss = {
                mostrarFormulario = false
                alimentoEnEdicion = null
            },
            onGuardar = viewModel::guardarAlimento,
            onEliminar = viewModel::eliminarAlimento
        )
    }
}

@Composable
private fun EstadoVacio(modifier: Modifier = Modifier, onAgregar: () -> Unit) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Restaurant,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "Aún no tienes alimentos",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Agrega los que comes seguido, con sus proteínas, carbohidratos y grasas por porción.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )
        Button(onClick = onAgregar) { Text("Agregar mi primer alimento") }
    }
}
