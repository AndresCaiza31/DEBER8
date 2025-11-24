public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int añoPublicacion;
    private boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int añoPublicacion) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede ser nulo o vacío.");
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacío.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede ser nulo o vacío.");
        }
        if (añoPublicacion < 1000 || añoPublicacion > 2025) {
            throw new IllegalArgumentException("El año de publicación debe estar entre 1000 y 2025.");
        }
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.estaPrestado = false;
    }

    public abstract double calcularMultaPorRetraso(int diasRetraso);

    public abstract int calcularTiempoMaximoPrestamo();

    public void prestar() {
        this.estaPrestado = true;
    }

    public void devolver() {
        this.estaPrestado = false;
    }

    @Override
    public String toString() {
        return "Código: " + codigo + ", Título: " + titulo + ", Autor: " + autor + ", Año: " + añoPublicacion + ", Prestado: " + (estaPrestado ? "Sí" : "No");
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public boolean isEstaPrestado() {
        return estaPrestado;
    }
}