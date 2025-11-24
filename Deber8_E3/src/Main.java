import java.util.List;
public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DE EXCEPCIONES EN CONSTRUCTORES ---");
        try {
            Producto p1 = new ProductoRopa("ROP-001", "Camisa", -5.0, 10, "M", "Algodón");
        } catch (PrecioInvalidoException e) {
            System.out.println("Excepción capturada (Precio negativo): " + e.getMessage());
        }

        try {
            Producto p2 = new ProductoRopa("", "Pantalón", 50.0, 10, "L", "Mezclilla");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Código vacío): " + e.getMessage());
        }

        Inventario inventario = new Inventario("MegaStore");

        System.out.println("\n--- AGREGAR 10 PRODUCTOS VÁLIDOS ---");

        ProductoElectronico pe1 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Laptop", 800.0, 10, "Dell", 24);
        ProductoElectronico pe2 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Mouse", 15.0, 3, "Logitech", 12);

        ProductoAlimenticio pa1 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Leche", 1.5, 20, "2025-12-31", "Refrigerado");
        ProductoAlimenticio pa2 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Pan", 2.0, 10, "2025-06-01", "Seco");

        ProductoRopa pr1 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Camisa", 25.0, 5, "M", "Algodón");
        ProductoRopa pr2 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Zapatos", 70.0, 2, "42", "Cuero");

        ProductoElectronico pe3 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Monitor", 250.0, 15, "Samsung", 36);
        ProductoAlimenticio pa3 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Manzanas", 0.5, 4, "2025-05-30", "Fresco");
        ProductoRopa pr3 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Falda", 30.0, 12, "S", "Lana");
        ProductoElectronico pe4 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Teclado", 50.0, 1, "Razer", 12);

        inventario.agregarProducto(pe1); inventario.agregarProducto(pe2);
        inventario.agregarProducto(pa1); inventario.agregarProducto(pa2);
        inventario.agregarProducto(pr1); inventario.agregarProducto(pr2);
        inventario.agregarProducto(pe3); inventario.agregarProducto(pa3);
        inventario.agregarProducto(pr3); inventario.agregarProducto(pe4);

        System.out.println("10 productos agregados.");

        System.out.println("\n--- PROBAR VENTAS EXITOSAS Y FALLIDAS ---");

        try {
            double venta1 = inventario.venderProducto(pe1.getCodigo(), 2);
            System.out.println("Venta Laptop exitosa: $" + String.format("%.2f", venta1) + ". Stock restante: " + pe1.getStock());

            inventario.venderProducto(pa1.getCodigo(), -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Cantidad negativa): " + e.getMessage());
        } catch (StockInsuficienteException | ProductoNoEncontradoException e) {
            System.out.println("Error de Venta: " + e.getMessage());
        }

        System.out.println("\n--- PROBAR VENTA CON STOCK INSUFICIENTE (StockInsuficienteException) ---");
        try {
            inventario.venderProducto(pe4.getCodigo(), 5);
        } catch (StockInsuficienteException e) {
            System.out.println("Excepción capturada (Stock Insuficiente): " + e.getMessage());
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error de Venta: " + e.getMessage());
        }

        System.out.println("\n--- PROBAR BÚSQUEDA INEXISTENTE (ProductoNoEncontradoException) ---");
        try {
            inventario.venderProducto("COD-9999", 1);
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Excepción capturada (Producto No Encontrado): " + e.getMessage());
        } catch (StockInsuficienteException e) {
            System.out.println("Error de Venta: " + e.getMessage());
        }

        System.out.println("\n--- CALCULAR VALOR TOTAL DEL INVENTARIO ---");
        try {
            double valorTotal = inventario.calcularValorTotalInventario();
            System.out.println("Valor total del inventario: $" + String.format("%.2f", valorTotal));
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- LISTAR PRODUCTOS CON STOCK < 5 ---");
        List<Producto> bajoStock = inventario.listarProductosBajoStock(5);
        for (Producto p : bajoStock) {
            System.out.println(p);
        }

        System.out.println("\n--- INVENTARIO SIN ORDENAR ---");
        for (Producto p : inventario.getProductos()) {
            System.out.println(p);
        }

        System.out.println("\n--- ORDENAR POR PRECIO FINAL Y MOSTRAR ---");
        inventario.ordenarPorPrecio();
        for (Producto p : inventario.getProductos()) {
            System.out.println(p);
        }
    }
}