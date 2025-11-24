public class ProductoElectronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock, String marca, int garantiaMeses) {
        super(codigo, nombre, precioBase, stock);
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede ser vacía.");
        }
        if (garantiaMeses <= 0) {
            throw new IllegalArgumentException("La garantía debe ser mayor a 0 meses.");
        }
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.12;
    }

    public int aplicarGarantia() {
        return garantiaMeses / 12;
    }

    public double aplicarGarantia(int mesesExtras) {
        if (mesesExtras <= 0) {
            throw new IllegalArgumentException("Los meses extras deben ser positivos.");
        }
        return getPrecioBase() * 0.005 * mesesExtras;
    }

    @Override
    public String toString() {
        return "Electrónico - " + super.toString() + ", Marca: " + marca + ", Garantía: " + garantiaMeses + " meses, Precio Final: $" + String.format("%.2f", calcularPrecioFinal());
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }
}