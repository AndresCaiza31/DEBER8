public abstract class Vehiculo{
    private String marca;
    private String modelo;
    private int anio;
    private double precio;
    final int anioMin = 1900;
    final int anioMax = 2025;

    public Vehiculo(String marca, String modelo, int anio, double precio){
        if (marca == null || marca.trim().isEmpty()){
            throw new IllegalArgumentException("La marca del vehículo no puede estar vacía.");
        }
        if (modelo == null || modelo.trim().isEmpty()){
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        if (anio < anioMin || anio > anioMax){
            throw new IllegalArgumentException("El año debe estar en el rango de (" + anioMin + ", " + anioMax + ")");
        }
        if (precio <= 0){
            throw new IllegalArgumentException("El precio debe ser un número positivo.");
        }
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
    }
    public abstract double calcularImpuestoCirculacion();

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                ", precio=" + precio +
                '}';
    }
}
