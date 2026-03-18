package cr.ac.ucenfotec.biblioteca.control;

import cr.ac.ucenfotec.biblioteca.dominio.Libro;
import cr.ac.ucenfotec.biblioteca.dominio.Miembro;
import cr.ac.ucenfotec.biblioteca.dominio.Prestamo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa la Biblioteca y gestiona sus colecciones.
 *
 * AGREGACIÓN con Libro: Los libros pueden existir fuera de la biblioteca.
 *   → La biblioteca "tiene" libros, pero los libros no dependen de ella.
 *
 * AGREGACIÓN con Miembro: Los miembros pueden existir fuera de la biblioteca.
 *
 * COMPOSICIÓN con Prestamo: Los préstamos son creados y destruidos
 *   dentro de la biblioteca. No tienen sentido sin ella.
 *
 * MODULARIDAD: Esta clase agrupa responsabilidades de almacenamiento
 *   y búsqueda, separadas de la lógica de negocio.
 */
public class Biblioteca {

    private String nombre;

    // AGREGACIÓN: La biblioteca tiene libros, pero los libros pueden existir solos
    private List<Libro> libros;

    // AGREGACIÓN: La biblioteca tiene miembros, pero los miembros pueden existir solos
    private List<Miembro> miembros;

    // COMPOSICIÓN: Los préstamos son creados y manejados dentro de la biblioteca
    private List<Prestamo> prestamos;


    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.miembros = new ArrayList<>();
        this.prestamos = new ArrayList<>(); // COMPOSICIÓN: creados aquí adentro
    }

    // ---- Gestión de Libros ----

    /**
     * Agrega un libro a la biblioteca.
     * @param libro Libro a agregar
     */
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    /**
     * Busca un libro por su ISBN.
     * @param isbn ISBN del libro
     * @return El libro encontrado, o null si no existe
     */
    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }
        return null;
    }

    /**
     * Retorna todos los libros de la biblioteca.
     */
    public List<Libro> getLibros() {
        return libros;
    }

    // ---- Gestión de Miembros ----

    /**
     * Agrega un miembro a la biblioteca.
     * @param miembro Miembro a agregar
     */
    public void agregarMiembro(Miembro miembro) {
        miembros.add(miembro);
    }

    /**
     * Busca un miembro por su ID.
     * @param id ID del miembro
     * @return El miembro encontrado, o null si no existe
     */
    public Miembro buscarMiembroPorId(int id) {
        for (Miembro miembro : miembros) {
            if (miembro.getId() == id) {
                return miembro;
            }
        }
        return null;
    }

    /**
     * Retorna todos los miembros de la biblioteca.
     */
    public List<Miembro> getMiembros() {
        return miembros;
    }

    //  Gestión de Préstamos (COMPOSICIÓN)

    /**
     * Agrega un préstamo a la lista interna (COMPOSICIÓN).
     * El préstamo solo existe dentro de la biblioteca.
     * @param prestamo Préstamo a registrar
     */
    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    /**
     * Retorna todos los préstamos registrados.
     */
    public List<Prestamo> getPrestamos() {
        return prestamos;
    }

    /**
     * Busca un préstamo activo para un libro determinado.
     * @param isbn ISBN del libro
     * @return El préstamo activo, o null si no existe
     */
    public Prestamo buscarPrestamoActivo(String isbn) {
        for (Prestamo p : prestamos) {
            if (p.getLibro().getIsbn().equalsIgnoreCase(isbn) && p.isActivo()) {
                return p;
            }
        }
        return null;
    }

    // ---- Getter del nombre ----

    public String getNombre() {
        return nombre;
    }
}
