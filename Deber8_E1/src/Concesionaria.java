import java.util.ArrayList;
import java.util.Comparator;

public class Concesionaria {
    private ArrayList<Vehiculo> inventario;

    public Concesionaria() {
        inventario = new ArrayList<>();
    }
    public void agregarVehiculo(Vehiculo v) {
        if (v == null) {
            throw new NullPointerException("No se puede agregar un vehículo nulo.");
        }
        inventario.add(v);
    }
    public double calcularTotalImpuestos() {
        if (inventario.isEmpty()) {
            throw new IllegalStateException("La lista de inventario está vacía.");
        }
        double totalImpuestos = 0;
        for (Vehiculo v : inventario) {
            totalImpuestos += v.calcularImpuestoCirculacion();
        }
        return totalImpuestos;
    }
    public Vehiculo obtenerVehiculoMasCaro() {
        if (inventario.isEmpty()) {
            throw new IllegalStateException("La lista de inventario está vacía.");
        }
        Vehiculo masCaro = inventario.get(0);
        for (Vehiculo v : inventario) {
            if (v.getPrecio() > masCaro.getPrecio()) {
                masCaro = v;
            }
        }
        return masCaro;
    }
    public void ordenarPorPrecio() {
        inventario.sort(Comparator.comparingDouble(Vehiculo::getPrecio));
    }
    public ArrayList<Vehiculo> getInventario() {
        return inventario;
    }
}