public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;
    private String especialidad;
    private boolean esEspecializada;

    public Revista(String codigo, String titulo, String autor, int añoPublicacion, int numeroEdicion, String especialidad, boolean esEspecializada) {
        super(codigo, titulo, autor, añoPublicacion);
        if (numeroEdicion <= 0) {
            throw new IllegalArgumentException("El número de edición debe ser positivo.");
        }
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede ser vacía.");
        }
        this.numeroEdicion = numeroEdicion;
        this.especialidad = especialidad;
        this.esEspecializada = esEspecializada;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) {
            throw new IllegalArgumentException("Los días de retraso no pueden ser negativos.");
        }
        if (esEspecializada) {
            return diasRetraso * 2.00;
        } else {
            return diasRetraso * 0.75;
        }
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        if (esEspecializada) {
            return 5;
        } else {
            return 7;
        }
    }

    @Override
    public String toString() {
        return "Revista - " + super.toString() + ", Edición: " + numeroEdicion + ", Especialidad: " + especialidad + ", Tipo: " + (esEspecializada ? "Especializada" : "Normal");
    }
}