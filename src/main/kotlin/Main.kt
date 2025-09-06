package org.example

import kotlinx.coroutines.runBlocking

fun main() = runBlocking{
    GestorPedidos(this).catalogoFoodExpress()
}