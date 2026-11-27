package mx.escuela.control.dao;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;
import mx.escuela.control.modelo.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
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

    private static final Map<TipoUsuario, Set<Permiso>> PERMISOS_POR_TIPO = crearPermisosPorTipo();

    private final Map<Integer, Usuario> usuarios = new HashMap<>();
    private final Set<String> correosRegistrados = new HashSet<>();

    /**
     * Guarda un usuario.
     *
     * @param usuario usuario a guardar
     * @throws IllegalStateException si el correo ya está registrado
     */
    public void guardar(Usuario usuario) {
        if (correosRegistrados.contains(usuario.getCorreo())) {
            throw new IllegalStateException("El correo ya está registrado: " + usuario.getCorreo());
        }
        usuarios.put(usuario.getId(), usuario);
        correosRegistrados.add(usuario.getCorreo());
    }

    /**
     * Busca un usuario por su identificador.
     *
     * @param id identificador del usuario
     * @return el usuario encontrado, o vacío si no existe
     */
    public Optional<Usuario> buscarPorId(int id) {
        return Optional.ofNullable(usuarios.get(id));
    }

    /**
     * Elimina un usuario por su identificador.
     *
     * @param id identificador del usuario
     */
    public void eliminar(int id) {
        Usuario usuarioEliminado = usuarios.remove(id);
        if (usuarioEliminado != null) {
            correosRegistrados.remove(usuarioEliminado.getCorreo());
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
        Usuario usuario = usuarios.get(idUsuario);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario inexistente: " + idUsuario);
        }
        return PERMISOS_POR_TIPO.get(usuario.getTipo()).contains(permiso);
    }

    /**
     * Lista todos los usuarios registrados.
     *
     * @return lista de usuarios
     */
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios.values());
    }

    /**
     * Define los permisos que corresponden a cada tipo de usuario.
     *
     * @return mapa inmutable de permisos por tipo
     */
    private static Map<TipoUsuario, Set<Permiso>> crearPermisosPorTipo() {
        Map<TipoUsuario, Set<Permiso>> permisos = new EnumMap<>(TipoUsuario.class);
        permisos.put(TipoUsuario.ADMINISTRADOR,
                Collections.unmodifiableSet(EnumSet.allOf(Permiso.class)));
        permisos.put(TipoUsuario.PROFESOR,
                Collections.unmodifiableSet(EnumSet.of(
                        Permiso.CALIFICAR,
                        Permiso.CONSULTAR_CALIFICACIONES)));
        permisos.put(TipoUsuario.ALUMNO,
                Collections.unmodifiableSet(EnumSet.of(
                        Permiso.CONSULTAR_CALIFICACIONES,
                        Permiso.INSCRIBIRSE_MATERIA)));
        return Collections.unmodifiableMap(permisos);
    }
}
