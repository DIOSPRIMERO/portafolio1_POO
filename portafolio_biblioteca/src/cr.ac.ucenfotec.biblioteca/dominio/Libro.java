package cr.ac.ucenfotec.biblioteca.dominio;

/**
 * Clase que representa un Libro en el sistema de biblioteca.
 *
 * ABSTRACCIÓN: Se abstraen solo los datos relevantes del libro
 * para el sistema (título, autor, ISBN, disponibilidad).
 *
 * ENCAPSULAMIENTO: Todos los atributos son privados y se acceden
 * únicamente mediante getters y setters.
 */
public class Libro {

    // Atributos privados (Encapsulamiento)
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;

    /**
     * Constructor de Libro.
     * @param titulo  Título del libro
     * @param autor   Autor del libro
     * @param isbn    Código ISBN único del libro
     */
    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = true; // Por defecto, el libro está disponible
    }

    // ---- Getters y Setters ----

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Representación en texto del libro.
     */
    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "Prestado";
        return "[" + isbn + "] " + titulo + " - " + autor + " (" + estado + ")";
    }
}
