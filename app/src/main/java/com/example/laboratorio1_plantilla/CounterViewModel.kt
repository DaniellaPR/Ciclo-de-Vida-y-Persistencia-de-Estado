package com.example.funcionallab

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    // counter_key es la clave para persistencia en disco si la RAM se llena
    private val _count = savedStateHandle.getMutableStateFlow("counter_key", 0)
    val count = _count.asStateFlow()

    fun increment() {
        _count.value++
    }
}