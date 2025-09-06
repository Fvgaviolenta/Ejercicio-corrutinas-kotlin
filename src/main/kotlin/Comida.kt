package org.example

data class Comida(override val nombre: String, override val precio: Int, val esPremium: Boolean):Producto(nombre,precio) {
}