public abstract class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    protected double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        if (numeroCuenta == null || numeroCuenta.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de cuenta no puede ser nulo o vacío.");
        }
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede ser nulo o vacío.");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a depositar debe ser positivo.");
        }
        this.saldo += monto;
    }
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a retirar debe ser positivo.");
        }
        if (this.saldo < monto) {
            throw new SaldoInsuficienteException("Saldo insuficiente para el retiro. Saldo actual: $" + String.format("%.2f", this.saldo));
        }
        this.saldo -= monto;
    }

    @Override
    public String toString() {
        return "N° Cuenta: " + numeroCuenta + ", Titular: " + titular + ", Saldo: $" + String.format("%.2f", saldo);
    }
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public String getTitular() {
        return titular;
    }
    public double getSaldo() {
        return saldo;
    }
}