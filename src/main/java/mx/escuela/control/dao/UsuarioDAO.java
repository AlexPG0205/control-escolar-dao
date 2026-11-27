package mx.escuela.control.dao;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.Usuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Acceso a datos de usuarios del sistema de control escolar.
 * Implementación en memoria.
 */
public class UsuarioDAO {

    private final Map<Integer, Usuario> usuariosPorId = new HashMap<>();
    private final Set<String> correos = new HashSet<>();

    /**
     * Guarda un usuario.
     *
     * @param usuario usuario a guardar
     * @throws IllegalStateException si el correo ya está registrado
     */
    public void guardar(Usuario usuario) {
        if (correos.contains(usuario.getCorreo())) {
            throw new IllegalStateException("El correo ya está registrado: " + usuario.getCorreo());
        }
        usuariosPorId.put(usuario.getId(), usuario);
        correos.add(usuario.getCorreo());
    }

    /**
     * Busca un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return el usuario encontrado, o vacío si no existe
     */
    public Optional<Usuario> buscarPorId(int id) {
        return Optional.ofNullable(usuariosPorId.get(id));
    }

    /**
     * Elimina un usuario por su identificador.
     *
     * @param id identificador del usuario
     */
    public void eliminar(int id) {
        Usuario eliminado = usuariosPorId.remove(id);
        if (eliminado != null) {
            correos.remove(eliminado.getCorreo());
        }
    }

    /**
     * Indica si un usuario tiene un permiso determinado.
     *
     * @param idUsuario identificador del usuario
     * @param permiso   permiso a verificar
     * @return {@code true} si el usuario tiene el permiso
     * @throws IllegalArgumentException si el usuario no existe
     */
    public boolean tienePermiso(int idUsuario, Permiso permiso) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario inexistente: " + idUsuario);
        }
        switch (usuario.getTipo()) {
            case ADMINISTRADOR:
                return true;
            case PROFESOR:
                return permiso == Permiso.CALIFICAR
                        || permiso == Permiso.CONSULTAR_CALIFICACIONES;
            case ALUMNO:
                return permiso == Permiso.CONSULTAR_CALIFICACIONES
                        || permiso == Permiso.INSCRIBIRSE_MATERIA;
            default:
                return false;
        }
    }

    /**
     * Lista todos los usuarios registrados.
     *
     * @return lista de usuarios
     */
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuariosPorId.values());
    }
}
