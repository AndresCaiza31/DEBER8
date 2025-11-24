public class CuentaInversion extends CuentaBancaria {
    private double montoMinimo;
    private double rendimientoAnual;

    public CuentaInversion(String numeroCuenta, String titular, double saldo, double montoMinimo, double rendimientoAnual) {
        super(numeroCuenta, titular, saldo);
        if (montoMinimo <= 0) {
            throw new IllegalArgumentException("El monto mínimo debe ser mayor a 0.");
        }
        if (rendimientoAnual < 0) {
            throw new IllegalArgumentException("El rendimiento anual no puede ser negativo.");
        }
        this.montoMinimo = montoMinimo;
        this.rendimientoAnual = rendimientoAnual;
    }

    @Override
    public void depositar(double monto) {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto a depositar debe ser positivo.");
        }
        if (monto < montoMinimo) {
            throw new MontoInvalidoException("El monto a depositar debe ser igual o superior al monto mínimo de inversión: $" + String.format("%.2f", montoMinimo));
        }
        this.saldo += monto;
    }

    public double calcularRendimientoAnual() {
        return saldo * rendimientoAnual;
    }

    public double calcularRendimientoXmeses(int meses) {
        return saldo * (rendimientoAnual / 12) * meses;
    }

    @Override
    public String toString() {
        return "Inversión - " + super.toString() + ", Mínimo: $" + String.format("%.2f", montoMinimo) + ", Rendimiento Anual: " + (rendimientoAnual * 100) + "%";
    }

    public double getMontoMinimo() {
        return montoMinimo;
    }

    public double getRendimientoAnual() {
        return rendimientoAnual;
    }
}