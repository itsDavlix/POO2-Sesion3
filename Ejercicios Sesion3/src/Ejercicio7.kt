interface Vehiculo {
    fun mover()
}

class Camion(val carga: String) : Vehiculo {
    override fun mover() {
        println("Camión transportando $carga en movimiento.")
    }
}

class Motocicleta(val marca: String) : Vehiculo {
    override fun mover() {
        println("Motocicleta $marca acelerando en ruta.")
    }
}

fun main() {
    val vehiculos: List<Vehiculo> = listOf(
        Camion("mercadería"),
        Motocicleta("Honda")
    )
    vehiculos.forEach { it.mover() }
}