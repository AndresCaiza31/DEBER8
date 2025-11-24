import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private ArrayList<Producto> productos;
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la tienda no puede ser vacío.");
        }
        this.nombreTienda = nombreTienda;
        this.productos = new ArrayList<>();
    }

    public static String generarCodigo(String categoria) {
        return categoria.toUpperCase().substring(0, 4) + "-1234";
    }

    public void agregarProducto(Producto p) {
        if (p == null) {
            throw new NullPointerException("No se puede agregar un producto nulo.");
        }
        productos.add(p);
    }

    private Producto buscarProducto(String codigo) throws ProductoNoEncontradoException {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException("Producto con código " + codigo + " no encontrado en el inventario.");
    }

    public double venderProducto(String codigo, int cantidad) throws ProductoNoEncontradoException, StockInsuficienteException {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a vender debe ser mayor a 0.");
        }

        Producto producto = buscarProducto(codigo);

        if (producto.getStock() < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente para la venta. Stock actual: " + producto.getStock());
        }

        producto.setStock(producto.getStock() - cantidad);
        return producto.calcularPrecioFinal() * cantidad;
    }

    public double calcularValorTotalInventario() {
        if (productos.isEmpty()) {
            throw new IllegalStateException("La lista de productos está vacía.");
        }
        double valorTotal = 0;
        for (Producto p : productos) {
            valorTotal += (p.calcularPrecioFinal() * p.getStock());
        }
        return valorTotal;
    }

    public List<Producto> listarProductosBajoStock(int stockMinimo) {
        List<Producto> bajoStock = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getStock() < stockMinimo) {
                bajoStock.add(p);
            }
        }
        return bajoStock;
    }
    public void ordenarPorPrecio() {
        int n = productos.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (productos.get(j).calcularPrecioFinal() > productos.get(j + 1).calcularPrecioFinal()) {
                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Inventario de ").append(nombreTienda).append(":\n");
        for (Producto p : productos) {
            sb.append("- ").append(p.toString()).append("\n");
        }
        return sb.toString();
    }


    public ArrayList<Producto> getProductos() {
        return productos;
    }
}