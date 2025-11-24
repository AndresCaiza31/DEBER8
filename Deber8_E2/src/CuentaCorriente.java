public class CuentaCorriente extends CuentaBancaria {
    private double limiteCredito;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo, double limiteCredito) {
        super(numeroCuenta, titular, saldo);
        if (limiteCredito < 0) {
            throw new IllegalArgumentException("El límite de crédito no puede ser negativo.");
        }
        this.limiteCredito = limiteCredito;
    }
    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a retirar debe ser positivo.");
        }
        double saldoDisponible = getSaldo() + limiteCredito;

        if (monto > saldoDisponible) {
            throw new SaldoInsuficienteException("Límite de crédito excedido. Saldo disponible: $" + String.format("%.2f", saldoDisponible));
        }
        this.saldo -= monto;
    }
    @Override
    public String toString() {
        return "Corriente - " + super.toString() + ", Límite Crédito: $" + String.format("%.2f", limiteCredito);
    }
    public double getLimiteCredito() {
        return limiteCredito;
    }
}