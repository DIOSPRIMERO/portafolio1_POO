package cr.ac.ucenfotec.biblioteca.ui;

import cr.ac.ucenfotec.biblioteca.control.Biblioteca;
import cr.ac.ucenfotec.biblioteca.control.GestorPrestamos;
import cr.ac.ucenfotec.biblioteca.dominio.Libro;
import cr.ac.ucenfotec.biblioteca.dominio.Miembro;
import cr.ac.ucenfotec.biblioteca.dominio.Prestamo;

import javax.swing.JOptionPane;
import java.util.List;


public class Main {

    // Objetos principales del sistema
    private static Biblioteca biblioteca = new Biblioteca("Biblioteca CENFOTEC");
    private static GestorPrestamos gestor = new GestorPrestamos();

    public static void main(String[] args) {

        // Cargar datos de ejemplo al iniciar
        cargarDatosEjemplo();

        // Mostrar menú principal en bucle
        boolean salir = false;
        while (!salir) {
            String[] opciones = {
                "1. Agregar Libro",
                "2. Agregar Miembro",
                "3. Realizar Préstamo",
                "4. Devolver Libro",
                "5. Ver todos los Libros",
                "6. Ver todos los Miembros",
                "7. Ver Préstamos Activos",
                "8. Salir"
            };

            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Bienvenido a " + biblioteca.getNombre() + "\nQué desea hacer?",
                    "Menú Principal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0: agregarLibro(); break;
                case 1: agregarMiembro(); break;
                case 2: realizarPrestamo(); break;
                case 3: devolverLibro(); break;
                case 4: verLibros(); break;
                case 5: verMiembros(); break;
                case 6: verPrestamosActivos(); break;
                case 7:
                default:
                    salir = true;
                    JOptionPane.showMessageDialog(null, "Hasta luego", "Salir", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }
        }
    }

    /**
     * Carga datos de ejemplo para demostrar el sistema.
     */
    private static void cargarDatosEjemplo() {
        // Agregar libros de ejemplo
        biblioteca.agregarLibro(new Libro("El Quijote", "Cervantes", "ISBN-001"));
        biblioteca.agregarLibro(new Libro("Cien años de soledad", "García Márquez", "ISBN-002"));
        biblioteca.agregarLibro(new Libro("Java: Cómo programar", "Deitel", "ISBN-003"));

        // Agregar miembros de ejemplo
        biblioteca.agregarMiembro(new Miembro(1, "Ana Rodríguez", "ana@email.com"));
        biblioteca.agregarMiembro(new Miembro(2, "Carlos Méndez", "carlos@email.com"));
    }

    /**
     * Opción 1: Agregar un nuevo libro.
     */
    private static void agregarLibro() {
        String titulo  = JOptionPane.showInputDialog(null, "Ingrese el título del libro:", "Agregar Libro", JOptionPane.QUESTION_MESSAGE);
        if (titulo == null || titulo.trim().isEmpty()) return;

        String autor   = JOptionPane.showInputDialog(null, "Ingrese el autor:", "Agregar Libro", JOptionPane.QUESTION_MESSAGE);
        if (autor == null || autor.trim().isEmpty()) return;

        String isbn    = JOptionPane.showInputDialog(null, "Ingrese el ISBN:", "Agregar Libro", JOptionPane.QUESTION_MESSAGE);
        if (isbn == null || isbn.trim().isEmpty()) return;

        // Verificar si el ISBN ya existe
        if (biblioteca.buscarLibroPorIsbn(isbn) != null) {
            JOptionPane.showMessageDialog(null, "Ya existe un libro con ese ISBN.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        biblioteca.agregarLibro(new Libro(titulo, autor, isbn));
        JOptionPane.showMessageDialog(null, "Libro agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Opción 2: Agregar un nuevo miembro.
     */
    private static void agregarMiembro() {
        String idTexto = JOptionPane.showInputDialog(null, "Ingrese el ID del miembro (número):", "Agregar Miembro", JOptionPane.QUESTION_MESSAGE);
        if (idTexto == null || idTexto.trim().isEmpty()) return;

        int id;
        try {
            id = Integer.parseInt(idTexto.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (biblioteca.buscarMiembroPorId(id) != null) {
            JOptionPane.showMessageDialog(null, "Ya existe un miembro con ese ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre:", "Agregar Miembro", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null || nombre.trim().isEmpty()) return;

        String correo = JOptionPane.showInputDialog(null, "Ingrese el correo:", "Agregar Miembro", JOptionPane.QUESTION_MESSAGE);
        if (correo == null || correo.trim().isEmpty()) return;

        biblioteca.agregarMiembro(new Miembro(id, nombre, correo));
        JOptionPane.showMessageDialog(null, "Miembro agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Opción 3: Realizar un préstamo.
     */
    private static void realizarPrestamo() {
        String isbn = JOptionPane.showInputDialog(null, "Ingrese el ISBN del libro a prestar:", "Realizar Préstamo", JOptionPane.QUESTION_MESSAGE);
        if (isbn == null || isbn.trim().isEmpty()) return;

        String idTexto = JOptionPane.showInputDialog(null, "Ingrese el ID del miembro:", "Realizar Préstamo", JOptionPane.QUESTION_MESSAGE);
        if (idTexto == null || idTexto.trim().isEmpty()) return;

        int idMiembro;
        try {
            idMiembro = Integer.parseInt(idTexto.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Llamar al gestor (DEPENDENCIA en acción)
        String resultado = gestor.realizarPrestamo(biblioteca, isbn.trim(), idMiembro);
        int tipo = resultado.startsWith("ÉXITO") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE;
        JOptionPane.showMessageDialog(null, resultado, "Resultado", tipo);
    }

    /**
     * Opción 4: Devolver un libro.
     */
    private static void devolverLibro() {
        String isbn = JOptionPane.showInputDialog(null, "Ingrese el ISBN del libro a devolver:", "Devolver Libro", JOptionPane.QUESTION_MESSAGE);
        if (isbn == null || isbn.trim().isEmpty()) return;

        String resultado = gestor.devolverLibro(biblioteca, isbn.trim());
        int tipo = resultado.startsWith("ÉXITO") ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE;
        JOptionPane.showMessageDialog(null, resultado, "Resultado", tipo);
    }

    /**
     * Opción 5: Mostrar todos los libros.
     */
    private static void verLibros() {
        List<Libro> libros = biblioteca.getLibros();
        if (libros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay libros registrados.", "Libros", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder(" Libros en la Biblioteca \n\n");
        for (Libro libro : libros) {
            sb.append(libro.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Libros", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Opción 6: Mostrar todos los miembros.
     */
    private static void verMiembros() {
        List<Miembro> miembros = biblioteca.getMiembros();
        if (miembros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay miembros registrados.", "Miembros", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("Miembros Registrados \n\n");
        for (Miembro miembro : miembros) {
            sb.append(miembro.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Miembros", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Opción 7: Mostrar préstamos activos.
     */
    private static void verPrestamosActivos() {
        List<Prestamo> prestamos = biblioteca.getPrestamos();
        StringBuilder sb = new StringBuilder(" Préstamos Activos \n\n");
        boolean hayActivos = false;

        for (Prestamo prestamo : prestamos) {
            if (prestamo.isActivo()) {
                sb.append(prestamo.toString()).append("\n\n");
                hayActivos = true;
            }
        }

        if (!hayActivos) {
            sb.append("No hay préstamos activos en este momento.");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Préstamos Activos", JOptionPane.INFORMATION_MESSAGE);
    }
}
