public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DE EXCEPCIONES EN VEHÍCULO ---");

        try {
            Vehiculo v1 = new Auto("Ford", "Fiesta", 1899, 10000);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Año < 1900): " + e.getMessage());
        }

        try {
            Vehiculo v2 = new Auto("Ford", "Fiesta", 2020, -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Precio negativo): " + e.getMessage());
        }

        Concesionaria concesionaria = new Concesionaria();

        System.out.println("\n--- PRUEBA DE CALCULAR TOTAL IMPUESTOS CON LISTA VACÍA ---");
        try {
            concesionaria.calcularTotalImpuestos();
        } catch (IllegalStateException e) {
            System.out.println("Excepción capturada (Lista vacía): " + e.getMessage());
        }

        System.out.println("\n--- AGREGANDO 6 VEHÍCULOS VÁLIDOS (2 de cada tipo) ---");

        try {
            concesionaria.agregarVehiculo(new Auto("Toyota", "Corolla", 2020, 20000, 5));
            concesionaria.agregarVehiculo(new Auto("Honda", "Civic", 2022, 25000));
            concesionaria.agregarVehiculo(new Moto("Yamaha", "MT-03", 2021, 5000, 321));
            concesionaria.agregarVehiculo(new Moto("Honda", "CBR-125", 2019, 3000, 125));
            concesionaria.agregarVehiculo(new Camion("Volvo", "FH16", 2018, 80000, 40.5));
            concesionaria.agregarVehiculo(new Camion("Scania", "R450", 2023, 100000, 30.0));
            System.out.println("6 vehículos agregados con éxito.");
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("Error al agregar vehículo: " + e.getMessage());
        }

        System.out.println("\n--- CALCULAR TOTAL DE IMPUESTOS CON LISTA LLENA ---");
        try {
            double totalImpuestos = concesionaria.calcularTotalImpuestos();
            System.out.println("Total de impuestos de circulación: $" + String.format("%.2f", totalImpuestos));
        } catch (IllegalStateException e) {
            System.out.println("Error al calcular impuestos: " + e.getMessage());
        }

        System.out.println("\n--- OBTENER Y MOSTRAR VEHÍCULO MÁS CARO ---");
        try {
            Vehiculo masCaro = concesionaria.obtenerVehiculoMasCaro();
            System.out.println("Vehículo más caro:");
            System.out.println(masCaro);
        } catch (IllegalStateException e) {
            System.out.println("Error al obtener vehículo más caro: " + e.getMessage());
        }

        System.out.println("\n--- INVENTARIO SIN ORDENAR ---");
        for (Vehiculo v : concesionaria.getInventario()) {
            System.out.println(v);
        }

        System.out.println("\n--- ORDENAR POR PRECIO Y MOSTRAR ---");
        concesionaria.ordenarPorPrecio();
        for (Vehiculo v : concesionaria.getInventario()) {
            System.out.println(v);
        }
    }
}