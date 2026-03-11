package com.example.corrutinesapp_2026_ii.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class MainViewModel: ViewModel() {
    var resultState by mutableStateOf("")
        private set

    var countTime by mutableStateOf(0)
        private set

    var terminaContador = false

    fun fetchData(){
        val job2 = viewModelScope.launch {
            delay(5000)
            resultState = "Respuesta de la web"
        }
        val job1 = viewModelScope.launch {
            for (i in 1..10){
                countTime = i
                delay(1000)
                if (i == 10){
                    terminaContador = true
                }
            }
        }
        if (terminaContador){
            job1.cancel()
            }
    }
}
