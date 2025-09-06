package org.example

import kotlinx.coroutines.CoroutineScope

class GestorPedidos(private val scope: CoroutineScope){

    private val estadoPedido = EstadoPedido(scope)

    suspend fun catalogoFoodExpress(){
        var totalPedido:Int
        var listaPedido = mutableListOf<Producto>()

        val catalogo = listOf<Producto>(
            Comida("Hamburgesa Clasica", 8990, esPremium = false),
            Comida("Salmon Grillado", 15990, esPremium = true),
            Bebida("CocaCola",1990, "mediano"),
            Bebida("Jugo natural", 2990, "grande")
        )
        println("*** CATALOGO FOOD-EXPRESS ***")
        catalogo.forEachIndexed{ index, producto ->
            println("${index + 1}. ${producto.nombre} - $${producto.precio}")
        }
        println("\nIngrese los productos que desea ingresar a su pedido separados por una coma (ej: 1,2,3...):")
        val entrada = readLine()
        println("\nTipo de cliente(regular/vip/premium), cualquier otro ingreso sera cosiderado como cliente sin descuento:")
        val tipoCliente = readLine()

        estadoPedido.enCurso()
        if (!entrada.isNullOrBlank()){
            val indices = entrada.split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .filter { it in 1..catalogo.size }
            if (indices.isEmpty()){
                println("No se ingresaron datos validos.")
            } else {
                indices.forEach{ index ->
                    listaPedido.add(catalogo[index-1])
                }

                totalPedido=0
                println("=== RESUMEN DEL PEDIDO ===")
                for (producto:Producto in listaPedido){
                    println("-${producto.nombre}:${producto.precio}")
                    totalPedido += producto.precio
                }
                println("Subtotal:$${totalPedido}")
                when(tipoCliente?.lowercase()){
                    "premium"->{
                        println("Descuento Premium(15%): -$${totalPedido*0.15}")
                        println("IVA:$${totalPedido*0.19}")
                        println("Total:$${(totalPedido+(totalPedido*0.19))-(totalPedido*0.15)}")
                    }
                    "vip"->{
                        println("Descuento VIP(10%): -$${totalPedido*0.10}")
                        println("IVA:$${totalPedido*0.19}")
                        println("Total:$${(totalPedido+(totalPedido*0.19))-(totalPedido*0.10)}")
                    }
                    "regular"->{
                        println("Descuento Regular(5%): -$${totalPedido*0.05}")
                        println("IVA:$${totalPedido*0.19}")
                        println("Total:$${(totalPedido+(totalPedido*0.19))-(totalPedido*0.05)}")
                    }
                    else ->{
                        println("- No se encontraron descuentos aplicables -")
                        println("IVA:$${totalPedido*0.19}")
                        println("Total:$${totalPedido+(totalPedido*0.19)}")
                    }
                }
                estadoPedido.finalizarDespuesDe(3000)

            }
        }
    }
}