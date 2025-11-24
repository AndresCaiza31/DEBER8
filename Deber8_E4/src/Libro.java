public class Libro extends MaterialBiblioteca {
    private int numPaginas;
    private String editorial;
    private boolean esDigital;

    public Libro(String codigo, String titulo, String autor, int añoPublicacion, int numPaginas, String editorial, boolean esDigital) {
        super(codigo, titulo, autor, añoPublicacion);
        if (numPaginas <= 0) {
            throw new IllegalArgumentException("El número de páginas debe ser positivo.");
        }
        if (editorial == null || editorial.trim().isEmpty()) {
            throw new IllegalArgumentException("La editorial no puede ser vacía.");
        }
        this.numPaginas = numPaginas;
        this.editorial = editorial;
        this.esDigital = esDigital;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) {
            throw new IllegalArgumentException("Los días de retraso no pueden ser negativos.");
        }
        if (esDigital) {
            return diasRetraso * 0.50;
        } else {
            return diasRetraso * 1.00;
        }
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        if (esDigital) {
            return 7;
        } else {
            return 15;
        }
    }

    @Override
    public String toString() {
        return "Libro - " + super.toString() + ", Páginas: " + numPaginas + ", Editorial: " + editorial + ", Tipo: " + (esDigital ? "Digital" : "Físico");
    }
}