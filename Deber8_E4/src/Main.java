import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- PRUEBAS DE EXCEPCIONES EN CONSTRUCTORES ---");

        try {
            MaterialBiblioteca m1 = new Libro("LIB-001", "", "Autor X", 2000, 100, "Editorial Y", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Título vacío): " + e.getMessage());
        }

        try {
            MaterialBiblioteca m2 = new Libro("LIB-002", "Título Z", "Autor A", 999, 100, "Editorial B", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada (Año < 1000): " + e.getMessage());
        }

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        System.out.println("\n--- PRUEBA DE AGREGAR MATERIAL CON CÓDIGO INVÁLIDO ---");
        try {
            MaterialBiblioteca m3 = new Libro("ABC-001", "Falla Código", "Autor", 2000, 100, "Edit", false);
            biblioteca.agregarMaterial(m3);
        } catch (CodigoInvalidoException e) {
            System.out.println("Excepción capturada (Código Inválido): " + e.getMessage());
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("Error de Creación: " + e.getMessage());
        }

        System.out.println("\n--- AGREGAR 8 MATERIALES VÁLIDOS ---");

        try {
            Libro l1 = new Libro("LIB-010", "Programación", "Deitel", 2020, 900, "Prentice", false);
            Libro l2 = new Libro("LIB-011", "Java Avanzado", "G. J.", 2015, 500, "Tech Press", true);

            Revista r1 = new Revista("REV-005", "Ciencia Hoy", "Varios", 2024, 1, "Física", true);
            Revista r2 = new Revista("REV-006", "Viajes", "Turismo S.A.", 2023, 10, "Viajes y Ocio", false);

            DVD d1 = new DVD("DVD-020", "Documental Historia", "PBS", 2010, 90, "Documental", false);
            DVD d2 = new DVD("DVD-021", "Película Acción", "Warner", 2022, 120, "Acción", true);

            Libro l3 = new Libro("LIB-012", "Cuentos Clásicos", "Anonimo", 1950, 200, "Clásica", false);
            Revista r3 = new Revista("REV-007", "Tecnología", "Tech", 2021, 5, "Informática", true);

            biblioteca.agregarMaterial(l1); biblioteca.agregarMaterial(l2);
            biblioteca.agregarMaterial(r1); biblioteca.agregarMaterial(r2);
            biblioteca.agregarMaterial(d1); biblioteca.agregarMaterial(d2);
            biblioteca.agregarMaterial(l3); biblioteca.agregarMaterial(r3);

            System.out.println("8 materiales agregados.");
        } catch (Exception e) {
            System.out.println("Error al agregar materiales: " + e.getMessage());
        }

        System.out.println("\n--- REALIZAR 4 PRÉSTAMOS EXITOSOS ---");
        try {
            biblioteca.prestarMaterial("LIB-010");
            biblioteca.prestarMaterial("REV-005");
            biblioteca.prestarMaterial("DVD-020");
            biblioteca.prestarMaterial("LIB-011");
            System.out.println("4 préstamos realizados.");
        } catch (Exception e) {
            System.out.println("Error al prestar: " + e.getMessage());
        }

        System.out.println("\n--- PROBAR PRÉSTAMO YA PRESTADO (MaterialNoDisponibleException) ---");
        try {
            biblioteca.prestarMaterial("LIB-010");
        } catch (MaterialNoDisponibleException e) {
            System.out.println("Excepción capturada (Material no disponible): " + e.getMessage());
        } catch (MaterialNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- PROBAR BÚSQUEDA INEXISTENTE (MaterialNoEncontradoException) ---");
        try {
            biblioteca.prestarMaterial("LIB-999");
        } catch (MaterialNoEncontradoException e) {
            System.out.println("Excepción capturada (Material no encontrado): " + e.getMessage());
        } catch (MaterialNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- DEVOLVER 2 MATERIALES CON MULTA ---");
        try {
            double multa1 = biblioteca.devolverMaterial("REV-005", 10);
            System.out.println("Multa por REV-005 (10 días): $" + String.format("%.2f", multa1));

            double multa2 = biblioteca.devolverMaterial("LIB-010", 5);
            System.out.println("Multa por LIB-010 (5 días): $" + String.format("%.2f", multa2));

        } catch (Exception e) {
            System.out.println("Error en la devolución: " + e.getMessage());
        }

        System.out.println("\n--- LISTAR MATERIALES DISPONIBLES ---");
        List<MaterialBiblioteca> disponibles = biblioteca.listarMaterialesDisponibles();
        for (MaterialBiblioteca m : disponibles) {
            System.out.println(m);
        }

        System.out.println("\n--- CATÁLOGO SIN ORDENAR ---");
        for (MaterialBiblioteca m : biblioteca.getCatalogo()) {
            System.out.println(m);
        }

        System.out.println("\n--- ORDENAR POR AÑO DE PUBLICACIÓN Y MOSTRAR ---");
        biblioteca.ordenarPorAnio();
        for (MaterialBiblioteca m : biblioteca.getCatalogo()) {
            System.out.println(m);
        }
    }
}