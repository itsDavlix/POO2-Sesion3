data class Pedido(
    val cliente: String,
    val platillo: String,
    val precio: Double
)

fun main() {
    val pedidos = listOf(
        Pedido("Rosa Mendoza", "Fritanga completa", 120.0),
        Pedido("Juan Castro", "Vaho con chicha", 85.0),
        Pedido("Laura Ríos", "Gallo pinto y carne", 65.0)
    )
    pedidos.forEach { p ->
        println("Cliente: ${p.cliente} | Platillo: ${p.platillo} | C$${p.precio}")
    }
}