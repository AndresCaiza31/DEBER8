public class DVD extends MaterialBiblioteca {
    private int duracionMinutos;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int añoPublicacion, int duracionMinutos, String genero, boolean tieneSubtitulos) {
        super(codigo, titulo, autor, añoPublicacion);
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva.");
        }
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("El género no puede ser vacío.");
        }
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.tieneSubtitulos = tieneSubtitulos;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) {
            throw new IllegalArgumentException("Los días de retraso no pueden ser negativos.");
        }
        return diasRetraso * 1.50;
    }

    public double calcularMultaPorRetraso(int diasRetraso, boolean esExtranjero) {
        double multaBase = calcularMultaPorRetraso(diasRetraso);
        if (esExtranjero) {
            return multaBase * 2;
        } else {
            return multaBase;
        }
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return 3;
    }

    @Override
    public String toString() {
        return "DVD - " + super.toString() + ", Duración: " + duracionMinutos + " min, Género: " + genero + ", Subtítulos: " + (tieneSubtitulos ? "Sí" : "No");
    }
}