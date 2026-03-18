package cr.ac.ucenfotec.biblioteca.dominio;

import java.time.LocalDate;

/**
 * Clase que representa un Préstamo de libro en la biblioteca.
 *
 * ASOCIACIÓN: Prestamo tiene referencias a Libro y Miembro.
 * Ambos objetos pueden existir sin el préstamo.
 *
 * ENCAPSULAMIENTO: Todos los atributos son privados.
 */
public class Prestamo {

    // Atributos privados (Encapsulamiento)
    private Libro libro;           // ASOCIACIÓN con Libro
    private Miembro miembro;       // ASOCIACIÓN con Miembro
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    /**
     * Constructor de Prestamo.
     * @param libro    Libro que se presta
     * @param miembro  Miembro que solicita el préstamo
     */
    public Prestamo(Libro libro, Miembro miembro) {
        this.libro = libro;
        this.miembro = miembro;
        this.fechaPrestamo = LocalDate.now();
        // La devolución esperada es en 7 días
        this.fechaDevolucion = LocalDate.now().plusDays(7);
        this.activo = true;
    }

    // ---- Getters y Setters ----

    public Libro getLibro() {
        return libro;
    }

    public Miembro getMiembro() {
        return miembro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    /**
     * Representación en texto del préstamo.
     */
    @Override
    public String toString() {
        String estado = activo ? "Activo" : "Devuelto";
        return "Préstamo [" + estado + "] | Libro: " + libro.getTitulo()
                + " | Miembro: " + miembro.getNombre()
                + " | Desde: " + fechaPrestamo
                + " | Hasta: " + fechaDevolucion;
    }
}
