package cr.ac.ucenfotec.biblioteca.dominio;

/**
 * Clase que representa un Miembro registrado en la biblioteca.
 *
 * ABSTRACCIÓN: Solo se almacenan los datos necesarios del miembro
 * para gestionar préstamos (id, nombre, correo).
 *
 * ENCAPSULAMIENTO: Todos los atributos son privados.
 */
public class Miembro {

    // Atributos privados (Encapsulamiento)
    private int id;
    private String nombre;
    private String correo;

    /**
     * Constructor de Miembro.
     * @param id      Identificador único del miembro
     * @param nombre  Nombre completo del miembro
     * @param correo  Correo electrónico del miembro
     */
    public Miembro(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // ---- Getters y Setters ----

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Representación en texto del miembro.
     */
    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | " + correo;
    }
}
