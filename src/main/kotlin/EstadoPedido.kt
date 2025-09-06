package org.example

import kotlinx.coroutines.*

class EstadoPedido(private val scope: CoroutineScope) {
    private var jobEnCurso:Job? = null
    private var jobFinalizar:Job? = null

    suspend fun enCurso(){
        println("Pedido en curso")
        println("Estado de pedido: en preparacion")
        jobEnCurso?.cancel()
        jobEnCurso = scope.launch {
            delay(2000L)
        }
        jobEnCurso?.join()
    }

    suspend fun finalizarDespuesDe(ms: Long=3000L){
        println("Pago en proceso...")
        jobFinalizar?.cancel()
        jobFinalizar = scope.launch {
            delay(ms)
            println("Pedido listo")
        }
        jobFinalizar?.join()
    }
}