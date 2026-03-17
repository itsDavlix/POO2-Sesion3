data class Producto(
    val nombre: String,
    val precio: Double,
    val cantidad: Int
)

fun main() {
    val productos = listOf(
        Producto("Arroz", 28.50, 100),
        Producto("Frijoles", 35.00, 80),
        Producto("Azúcar", 22.00, 60),
        Producto("Aceite", 55.00, 40),
        Producto("Jabón", 18.00, 50)
    )
    productos.forEach { p ->
        println("${p.nombre} | C$${p.precio} | Stock: ${p.cantidad}")
    }
}