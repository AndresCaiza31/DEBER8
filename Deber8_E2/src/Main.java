public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DE EXCEPCIONES EN CONSTRUCTORES ---");

        try {
            CuentaBancaria c1 = new CuentaAhorros(Banco.generarNumeroCuenta(), "", 100, 0.05);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Titular vacío): " + e.getMessage());
        }

        try {
            CuentaBancaria c2 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Juan", -10, 0.05);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Saldo negativo): " + e.getMessage());
        }

        Banco banco = new Banco("MiBancoGlobal");

        System.out.println("\n--- AGREGAR 6 CUENTAS VÁLIDAS (2 de cada tipo) ---");

        CuentaAhorros ca1 = new CuentaAhorros("1111111111", "Ana Gomez", 100.0, 0.05);
        CuentaAhorros ca2 = new CuentaAhorros("2222222222", "Luis Perez", 49.0, 0.03);

        CuentaCorriente cc1 = new CuentaCorriente("3333333333", "Carlos Soto", 500.0, 200.0);
        CuentaCorriente cc2 = new CuentaCorriente("4444444444", "Elena Diaz", 1000.0, 50.0);

        CuentaInversion ci1 = new CuentaInversion("5555555555", "Ricardo Mora", 5000.0, 1000.0, 0.10);
        CuentaInversion ci2 = new CuentaInversion("6666666666", "Sofia Vega", 100.0, 50.0, 0.08);

        banco.abrirCuenta(ca1);
        banco.abrirCuenta(ca2);
        banco.abrirCuenta(cc1);
        banco.abrirCuenta(cc2);
        banco.abrirCuenta(ci1);
        banco.abrirCuenta(ci2);

        System.out.println("Cuentas agregadas con números fijos para prueba: 1111... a 6666...");

        System.out.println("\n--- REALIZAR DEPÓSITOS Y RETIROS ---");

        try {
            ca1.depositar(20.0);
            System.out.println("Depósito exitoso en " + ca1.getNumeroCuenta() + ". Saldo: " + String.format("%.2f", ca1.getSaldo()));

            ca1.retirar(50.0);
            System.out.println("Retiro exitoso de " + ca1.getNumeroCuenta() + ". Saldo: " + String.format("%.2f", ca1.getSaldo()));
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error de Saldo Insuficiente: " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA DE RETIRO CON SALDO INSUFICIENTE (SaldoInsuficienteException) ---");
        try {
            ca2.retirar(50.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Excepción capturada (Retiro Cuenta Ahorros): " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA RETIRO CON LÍMITE DE CRÉDITO EXCEDIDO (SaldoInsuficienteException) ---");
        try {
            cc1.retirar(801.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Excepción capturada (Retiro Cuenta Corriente): " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA DE MONTO NEGATIVO (MontoInvalidoException) ---");
        try {
            ci1.depositar(-100.0);
        } catch (MontoInvalidoException e) {
            System.out.println("Excepción capturada (Monto negativo): " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA DE DEPÓSITO INFERIOR AL MONTO MÍNIMO (MontoInvalidoException) ---");
        try {
            ci1.depositar(500.0);
        } catch (MontoInvalidoException e) {
            System.out.println("Excepción capturada (Monto Mínimo): " + e.getMessage());
        }

        System.out.println("\n--- PRUEBA DE TRANSFERENCIA EXITOSA Y FALLIDA ---");
        try {
            banco.transferir("3333333333", "4444444444", 100.0);
            System.out.println("Transferencia exitosa: $100.00 de 3333... a 4444...");
            System.out.println("Saldo Origen (3333...): " + String.format("%.2f", cc1.getSaldo()));
            System.out.println("Saldo Destino (4444...): " + String.format("%.2f", cc2.getSaldo()));

            banco.transferir("3333333333", "4444444444", 10000.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Excepción capturada (Transferencia Fallida): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de Argumento: " + e.getMessage());
        }

        System.out.println("\n--- CALCULAR SALDO TOTAL DEL BANCO ---");
        try {
            double saldoTotal = banco.obtenerSaldoTotal();
            System.out.println("Saldo total del banco: $" + String.format("%.2f", saldoTotal));
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- APLICAR INTERESES Y PROBAR CuentaInactivaException ---");
        try {
            banco.aplicarInteresesAhorro();
            System.out.println("Intereses aplicados a las Cuentas de Ahorros. Saldo 1111...: " + String.format("%.2f", ca1.getSaldo()));
        } catch (CuentaInactivaException e) {
            System.out.println("Excepción capturada (Cuenta Inactiva): " + e.getMessage());
        }

        CuentaAhorros ca3 = new CuentaAhorros(Banco.generarNumeroCuenta(), "Test Cero", 0.0, 0.05);
        banco.abrirCuenta(ca3);
        try {
            banco.aplicarInteresesAhorro();
        } catch (CuentaInactivaException e) {
            System.out.println("Excepción capturada (Cuenta Inactiva saldo $0): " + e.getMessage());
        }

        System.out.println("\n--- ORDENAR POR SALDO Y MOSTRAR ---");
        banco.ordenarPorSaldo();
        for (CuentaBancaria c : banco.getCuentas()) {
            System.out.println(c);
        }
    }
}