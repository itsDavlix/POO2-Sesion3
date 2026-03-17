class CuentaBancaria(
    private val numeroCuenta: String,
    private var saldo: Double
) {
    fun depositar(monto: Double) {
        if (monto > 0) { saldo += monto; println("Depósito: C$$monto") }
    }
    fun retirar(monto: Double) {
        if (monto <= saldo) { saldo -= monto; println("Retiro: C$$monto") }
        else println("Saldo insuficiente")
    }
    fun consultarSaldo() = println("Cuenta: $numeroCuenta | Saldo: C$$saldo")
}

fun main() {
    val cuenta = CuentaBancaria("001-234-567", 5000.0)
    cuenta.consultarSaldo()
    cuenta.depositar(2000.0)
    cuenta.retirar(1500.0)
    cuenta.consultarSaldo()
}