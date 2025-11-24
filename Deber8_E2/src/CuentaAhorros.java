public class CuentaAhorros extends CuentaBancaria {
    private double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldo, double tasaInteres) {
        super(numeroCuenta, titular, saldo);
        if (tasaInteres < 0 || tasaInteres > 1) {
            throw new IllegalArgumentException("La tasa de interés debe estar entre 0 y 1.");
        }
        this.tasaInteres = tasaInteres;
    }

    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a retirar debe ser positivo.");
        }
        if (getSaldo() < monto) {
            throw new SaldoInsuficienteException("Saldo insuficiente para el retiro.");
        }
        if (getSaldo() - monto < 50) {
            throw new SaldoInsuficienteException("El saldo restante no puede ser inferior a $50 después del retiro.");
        }
        this.saldo -= monto;
    }

    public void aplicarIntereses(){
        this.saldo += (this.saldo * tasaInteres);
    }

    @Override
    public String toString() {
        return "Ahorros - " + super.toString() + ", Tasa Interés: " + (tasaInteres * 100) + "%";
    }

    public double getTasaInteres(){
        return tasaInteres;
    }
}