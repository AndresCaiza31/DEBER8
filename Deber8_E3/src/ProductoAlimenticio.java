public class ProductoAlimenticio extends Producto {
    private String fechaVencimiento;
    private String requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock, String fechaVencimiento, String requiereRefrigeracion) {
        super(codigo, nombre, precioBase, stock);
        if (fechaVencimiento == null || fechaVencimiento.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha de vencimiento no puede ser vacía.");
        }
        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    @Override
    public String toString() {
        return "Alimenticio - " + super.toString() + ", Vencimiento: " + fechaVencimiento + ", Precio Final: $" + String.format("%.2f", calcularPrecioFinal());
    }
}