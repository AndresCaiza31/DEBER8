public class Moto extends Vehiculo{
    private double cilindrada;

    public Moto(String marca, String modelo, int anio, double precio, double cilindrada) {
        super(marca, modelo, anio, precio);
        if (cilindrada <= 0){
            throw new IllegalArgumentException("La cilindrada tiene que ser un número positivo");
        }
        this.cilindrada = cilindrada;
    }
    public double getCilindrada() {
        return cilindrada;
    }
    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;
    }
    @Override
    public double calcularImpuestoCirculacion() {
        if (cilindrada <= 250){
            return getPrecio() * 0.02;
        } else {
            return getPrecio() * 0.04;
        }
    }
    @Override
    public String toString(){
        return super.toString() + ", Cilindrada = " + cilindrada + ", Impuesto = " + calcularImpuestoCirculacion();
    }
}
