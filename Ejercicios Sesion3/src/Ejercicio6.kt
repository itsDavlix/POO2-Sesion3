class Taxi(
    val placa: String,
    val conductor: String,
    val modelo: String
) {
    fun iniciarServicio() {
        println("Taxi $modelo [$placa] - Conductor: $conductor en servicio.")
    }
}

fun main() {
    val t1 = Taxi("GRA-1234", "Roberto Díaz", "Toyota Corolla 2020")
    val t2 = Taxi("GRA-5678", "Miguel Sánchez", "Hyundai Accent 2021")
    val t3 = Taxi("GRA-9012", "Ana Torres", "Nissan Sentra 2019")
    t1.iniciarServicio(); t2.iniciarServicio(); t3.iniciarServicio()
}