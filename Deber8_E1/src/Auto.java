public class Auto extends Vehiculo{
    private int numPuertas;

    public Auto(String marca, String modelo, int anio, double precio, int numPuertas) {
        super(marca, modelo, anio, precio);
        if (numPuertas < 0){
            throw new IllegalArgumentException("El número de puertas debe ser un número entero positvo");
        }
        this.numPuertas = numPuertas;
    }
    public Auto(String marca, String modelo, int anio, double precio){
        this(marca, modelo, anio, precio, 4);
    }
    public int getNumPuertas() {
        return numPuertas;
    }
    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }
    @Override
    public double calcularImpuestoCirculacion() {
        return getPrecio() * 0.05;
    }
    @Override
    public String toString(){
        return super.toString() + ", Puertas = " + numPuertas + ", Impuesto = " + calcularImpuestoCirculacion();
    }
}
