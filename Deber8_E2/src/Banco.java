import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class Banco {

    private ArrayList<CuentaBancaria> cuentas;
    private String nombre;

    public Banco(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del banco no puede ser nulo o vacío.");
        }
        this.nombre = nombre;
        this.cuentas = new ArrayList<>();
    }

    public static String generarNumeroCuenta() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rnd.nextInt(10));
        }
        return sb.toString();
    }

    public void abrirCuenta(CuentaBancaria cuenta) {
        if (cuenta == null) {
            throw new NullPointerException("No se puede abrir una cuenta nula.");
        }
        cuentas.add(cuenta);
    }

    private CuentaBancaria buscarCuenta(String numero) {
        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(numero)) {
                return c;
            }
        }
        return null;
    }

    public void transferir(String origen, String destino, double monto) throws SaldoInsuficienteException {
        if (monto <= 0) {
            throw new MontoInvalidoException("El monto de transferencia debe ser positivo.");
        }

        CuentaBancaria cuentaOrigen = buscarCuenta(origen);
        CuentaBancaria cuentaDestino = buscarCuenta(destino);

        if (cuentaOrigen == null || cuentaDestino == null) {
            throw new IllegalArgumentException("Una o ambas cuentas no existen.");
        }
        cuentaOrigen.retirar(monto);
        cuentaDestino.depositar(monto);
    }

    public void aplicarInteresesAhorro() {
        boolean listaVacia = true;
        for (CuentaBancaria c : cuentas) {
            listaVacia = false;
            if (c instanceof CuentaAhorros) {
                if (c.getSaldo() == 0) {
                    throw new CuentaInactivaException("No se pueden aplicar intereses a una cuenta de ahorros con saldo $0.");
                }
                ((CuentaAhorros) c).aplicarIntereses();
            }
        }
        if (listaVacia) {
            throw new IllegalStateException("La lista de cuentas está vacía.");
        }
    }

    public double obtenerSaldoTotal() {
        if (cuentas.isEmpty()) {
            throw new IllegalStateException("La lista de cuentas está vacía.");
        }
        double total = 0;
        for (CuentaBancaria c : cuentas) {
            total += c.getSaldo();
        }
        return total;
    }

    public void ordenarPorSaldo() {
        cuentas.sort(Comparator.comparingDouble(CuentaBancaria::getSaldo));
    }

    public ArrayList<CuentaBancaria> getCuentas() {
        return cuentas;
    }
}