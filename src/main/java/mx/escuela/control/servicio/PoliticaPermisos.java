package mx.escuela.control.servicio;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;

/**
 * Decide los permisos disponibles según el tipo de usuario.
 */
public class PoliticaPermisos {

    /**
     * Indica si un tipo de usuario tiene un permiso determinado.
     *
     * @param tipo    tipo de usuario
     * @param permiso permiso a verificar
     * @return {@code true} si el tipo de usuario tiene el permiso
     */
    public boolean tienePermiso(TipoUsuario tipo, Permiso permiso) {
        return switch (tipo) {
            case ADMINISTRADOR -> true;
            case PROFESOR -> permiso == Permiso.CALIFICAR
                    || permiso == Permiso.CONSULTAR_CALIFICACIONES;
            case ALUMNO -> permiso == Permiso.CONSULTAR_CALIFICACIONES
                    || permiso == Permiso.INSCRIBIRSE_MATERIA;
        };
    }
}
