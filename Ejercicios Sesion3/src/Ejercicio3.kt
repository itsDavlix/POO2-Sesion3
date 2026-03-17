class Bus(
    val numeroRuta: Int,
    val capacidad: Int,
    val conductor: String
) {
    fun iniciarRuta() {
        println("Bus Ruta $numeroRuta conducido por $conductor ha iniciado.")
        println("Capacidad: $capacidad pasajeros.")
    }
}

fun main() {
    val bus1 = Bus(118, 45, "Juan Pérez")
    val bus2 = Bus(209, 60, "Pedro López")
    bus1.iniciarRuta()
    bus2.iniciarRuta()
}