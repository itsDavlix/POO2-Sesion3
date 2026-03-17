open class Empleado(
    val nombre: String,
    val salario: Double
) {
    open fun mostrarInfo() {
        println("Empleado: $nombre | Salario: C$$salario")
    }
}

class Programador(
    nombre: String,
    salario: Double,
    val lenguaje: String
) : Empleado(nombre, salario) {
    override fun mostrarInfo() {
        super.mostrarInfo()
        println("Lenguaje: $lenguaje")
    }
}

fun main() {
    val prog = Programador("Luis Rivas", 25000.0, "Kotlin")
    prog.mostrarInfo()
}