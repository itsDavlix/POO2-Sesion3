class Estudiante(
    val nombre: String,
    val carnet: String,
    val carrera: String,
    val año: Int
) {
    fun mostrarDatos() {
        println("================================")
        println("Nombre : $nombre")
        println("Carnet : $carnet")
        println("Carrera: $carrera")
        println("Año    : $año")
    }
}

fun main() {
    val e1 = Estudiante("Ana López", "2024-001", "Ingeniería en Sistemas", 1)
    val e2 = Estudiante("Carlos Martínez", "2023-045", "Ingeniería en Sistemas", 2)
    val e3 = Estudiante("María García", "2022-112", "Ingeniería en Sistemas", 3)
    e1.mostrarDatos(); e2.mostrarDatos(); e3.mostrarDatos()
}