package org.example

data class Bebida(override val nombre: String, override val precio: Int, val tamanio:String):Producto(nombre, precio) {
}