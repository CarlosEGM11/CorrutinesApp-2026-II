package com.example.corrutinesapp_2026_ii.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable.isActive
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    var resultState by mutableStateOf("")
        private set

    var countTime by mutableStateOf(0)
        private set

    private var job: Job? = null

    fun fetchData() {
        job = viewModelScope.launch {

            resultState = "Iniciando contador 1"
            contador1()

            resultState = "Iniciando contador 2"
            contador2()

            resultState = "Respuesta obtenida de la Web"
        }
    }

    suspend fun contador1() {
        for (i in 1..10) {
            if (!isActive) return
            countTime = i
            delay(1000)
        }
    }

    suspend fun contador2() {
        for (i in 1..10) {
            if (!isActive) return
            countTime = i
            delay(1000)
        }
    }

    fun cancelProcess() {
        job?.cancel()
        resultState = "Proceso cancelado"
        countTime = 0
    }
}

/*
Este es un proceso síncrono
fun bloqueoApp(){
        Thread.sleep(5000)
        resultState = "Respuesta obtenida de la Web"
    }
} */