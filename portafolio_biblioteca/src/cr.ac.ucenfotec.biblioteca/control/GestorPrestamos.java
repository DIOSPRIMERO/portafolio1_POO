package cr.ac.ucenfotec.biblioteca.control;

import cr.ac.ucenfotec.biblioteca.dominio.Libro;
import cr.ac.ucenfotec.biblioteca.dominio.Miembro;
import cr.ac.ucenfotec.biblioteca.dominio.Prestamo;

/**
 * Clase que gestiona la lógica de préstamos y devoluciones.
 *
 * DEPENDENCIA: Esta clase depende de Biblioteca, Libro y Miembro
 *   como parámetros en sus métodos. Si esas clases cambian,
 *   esta clase podría verse afectada.
 *
 * MODULARIDAD: La lógica de préstamos está separada de la
 *   clase Biblioteca para facilitar mantenimiento.
 */
public class GestorPrestamos {

    /**
     * Realiza un préstamo de un libro a un miembro.
     *
     * DEPENDENCIA: Recibe Biblioteca, usa Libro y Miembro internamente.
     *
     * @param biblioteca La biblioteca donde se registra el préstamo
     * @param isbn       ISBN del libro a prestar
     * @param idMiembro  ID del miembro que solicita el préstamo
     * @return Mensaje con el resultado de la operación
     */
    public String realizarPrestamo(Biblioteca biblioteca, String isbn, int idMiembro) {

        // Buscar el libro (DEPENDENCIA con Libro)
        Libro libro = biblioteca.buscarLibroPorIsbn(isbn);
        if (libro == null) {
            return "ERROR, No se encontró un libro con ISBN: " + isbn;
        }

        // Verificar disponibilidad
        if (!libro.isDisponible()) {
            return "ERROR: El libro '" + libro.getTitulo() + "' no está disponible.";
        }

        // Buscar el miembro (DEPENDENCIA con Miembro)
        Miembro miembro = biblioteca.buscarMiembroPorId(idMiembro);
        if (miembro == null) {
            return "ERROR: No se encontró un miembro con ID: " + idMiembro;
        }

        // Crear el préstamo y registrarlo (COMPOSICIÓN en Biblioteca)
        Prestamo prestamo = new Prestamo(libro, miembro);
        biblioteca.agregarPrestamo(prestamo);

        // Marcar libro como no disponible
        libro.setDisponible(false);

        return "ÉXITO: Préstamo registrado.\n" + prestamo.toString();
    }

    /**
     * Registra la devolución de un libro.
     *
     * DEPENDENCIA: Recibe Biblioteca y usa el ISBN para localizar el préstamo.
     *
     * @param biblioteca La biblioteca donde se busca el préstamo
     * @param isbn       ISBN del libro que se devuelve
     * @return Mensaje con el resultado de la operación
     */
    public String devolverLibro(Biblioteca biblioteca, String isbn) {

        // Buscar préstamo activo (DEPENDENCIA con Biblioteca)
        Prestamo prestamo = biblioteca.buscarPrestamoActivo(isbn);
        if (prestamo == null) {
            return "ERROR: No hay un préstamo activo para el libro con ISBN: " + isbn;
        }

        // Marcar préstamo como finalizado
        prestamo.setActivo(false);

        // Marcar libro como disponible
        prestamo.getLibro().setDisponible(true);

        return "ÉXITO: Libro '" + prestamo.getLibro().getTitulo() + "' devuelto correctamente.";
    }
}
