package com.example.laboratorio1_plantilla

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow

class CounterViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {

    // counter_key es la clave para la persistencia
    private val COUNTER_KEY = "counter_key"

    // La función correcta en Android es getStateFlow (no getMutableStateFlow)
    val count: StateFlow<Int> = savedStateHandle.getStateFlow(COUNTER_KEY, 0)

    fun increment() {
        // Para actualizar el contador, leemos el valor del SavedStateHandle...
        val currentValue = savedStateHandle.get<Int>(COUNTER_KEY) ?: 0

        // ...y lo guardamos de nuevo. Esto hace que el StateFlow se actualice automáticamente
        savedStateHandle[COUNTER_KEY] = currentValue + 1
    }
}