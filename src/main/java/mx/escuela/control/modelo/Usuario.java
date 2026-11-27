package mx.escuela.control.modelo;

/**
 * Representa a un usuario del sistema de control escolar.
 */
public class Usuario {

    private int id;
    private String nombre;
    private String correo;
    private TipoUsuario tipo;

    /**
     * Crea un usuario con todos sus atributos.
     *
     * @param id     identificador del usuario
     * @param nombre nombre completo del usuario
     * @param correo correo electrónico del usuario
     * @param tipo   tipo de usuario
     */
    public Usuario(int id, String nombre, String correo, TipoUsuario tipo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "id=" + id
                + ", nombre='" + nombre + '\''
                + ", correo='" + correo + '\''
                + ", tipo=" + tipo
                + '}';
    }
}
