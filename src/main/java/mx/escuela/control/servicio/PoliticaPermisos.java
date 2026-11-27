package mx.escuela.control.servicio;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;

import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/**
 * Decide los permisos disponibles según el tipo de usuario.
 */
public class PoliticaPermisos {

    private static final Map<TipoUsuario, Set<Permiso>> PERMISOS_RESTRINGIDOS = crearPermisosRestringidos();

    /**
     * Indica si un tipo de usuario tiene un permiso determinado.
     *
     * @param tipo    tipo de usuario
     * @param permiso permiso a verificar
     * @return {@code true} si el tipo de usuario tiene el permiso
     */
    public boolean tienePermiso(TipoUsuario tipo, Permiso permiso) {
        if (tipo == TipoUsuario.ADMINISTRADOR) {
            return true;
        }
        return PERMISOS_RESTRINGIDOS.get(tipo).contains(permiso);
    }

    /**
     * Define los permisos de los tipos de usuario con acceso restringido.
     *
     * @return mapa inmutable de permisos por tipo
     */
    private static Map<TipoUsuario, Set<Permiso>> crearPermisosRestringidos() {
        Map<TipoUsuario, Set<Permiso>> permisos = new EnumMap<>(TipoUsuario.class);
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
