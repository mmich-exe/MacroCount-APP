package com.example.macrocount.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.macrocount.repository.AlimentoRepository

/** HomeViewModel necesita el repositorio en su constructor; esta fábrica le dice a Android cómo crearlo. */
class HomeViewModelFactory(
    private val repository: AlimentoRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            "ViewModel desconocido: ${modelClass.name}"
        }
        return HomeViewModel(repository) as T
    }
}
