package mx.escuela.control.dao;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.Usuario;

import java.util.List;
import java.util.Optional;

/**
 * Acceso a datos de usuarios del sistema de control escolar.
 * Esqueleto sin implementación.
 */
public class UsuarioDAO {

    /**
     * Guarda un usuario.
     *
     * @param usuario usuario a guardar
     */
    public void guardar(Usuario usuario) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Busca un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return el usuario encontrado, o vacío si no existe
     */
    public Optional<Usuario> buscarPorId(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Elimina un usuario por su identificador.
     *
     * @param id identificador del usuario
     */
    public void eliminar(int id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Indica si un usuario tiene un permiso determinado.
     *
     * @param idUsuario identificador del usuario
     * @param permiso   permiso a verificar
     * @return {@code true} si el usuario tiene el permiso
     */
    public boolean tienePermiso(int idUsuario, Permiso permiso) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    /**
     * Lista todos los usuarios registrados.
     *
     * @return lista de usuarios
     */
    public List<Usuario> listarTodos() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
