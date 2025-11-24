import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Biblioteca {
    private ArrayList<MaterialBiblioteca> catalogo;
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la tienda no puede ser vacío.");
        }
        this.nombre = nombre;
        this.catalogo = new ArrayList<>();
    }

    public static String validarCodigo(String codigo) throws CodigoInvalidoException {
        if (codigo.matches("LIB-\\d{3}") || codigo.matches("REV-\\d{3}") || codigo.matches("DVD-\\d{3}")) {
            return codigo;
        } else {
            throw new CodigoInvalidoException("El formato del código debe ser LIB-XXX, REV-XXX o DVD-XXX.");
        }
    }

    public static String generarCodigoMaterial(String tipo) {
        Random rnd = new Random();
        String prefijo = tipo.toUpperCase().substring(0, 3);
        String numero = String.format("%03d", rnd.nextInt(1000));
        return prefijo + "-" + numero;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException {
        if (m == null) {
            throw new NullPointerException("No se puede agregar material nulo.");
        }
        validarCodigo(m.getCodigo());
        catalogo.add(m);
    }
    public MaterialBiblioteca buscarMaterial(String codigo) throws MaterialNoEncontradoException {
        for (MaterialBiblioteca m : catalogo) {
            if (m.getCodigo().equals(codigo)) {
                return m;
            }
        }
        throw new MaterialNoEncontradoException("Material con código " + codigo + " no encontrado en el catálogo.");
    }
    public void prestarMaterial(String codigo) throws MaterialNoEncontradoException, MaterialNoDisponibleException {
        MaterialBiblioteca material = buscarMaterial(codigo);

        if (material.isEstaPrestado()) {
            throw new MaterialNoDisponibleException("El material " + codigo + " ya está prestado.");
        }

        material.prestar();
    }
    public double devolverMaterial(String codigo, int diasRetraso) throws MaterialNoEncontradoException {
        if (diasRetraso < 0) {
            throw new IllegalArgumentException("Los días de retraso no pueden ser negativos.");
        }

        MaterialBiblioteca material = buscarMaterial(codigo);

        material.devolver();
        return material.calcularMultaPorRetraso(diasRetraso);
    }
    public List<MaterialBiblioteca> listarMaterialesDisponibles() {
        List<MaterialBiblioteca> disponibles = new ArrayList<>();
        for (MaterialBiblioteca m : catalogo) {
            if (!m.isEstaPrestado()) {
                disponibles.add(m);
            }
        }
        return disponibles;
    }
    public void ordenarPorAnio() {
        int n = catalogo.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (catalogo.get(j).getAñoPublicacion() > catalogo.get(j + 1).getAñoPublicacion()) {

                    MaterialBiblioteca temp = catalogo.get(j);
                    catalogo.set(j, catalogo.get(j + 1));
                    catalogo.set(j + 1, temp);
                }
            }
        }
    }
    public ArrayList<MaterialBiblioteca> getCatalogo() {
        return catalogo;
    }
}