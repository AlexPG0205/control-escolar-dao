package mx.escuela.control.servicio;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;

/**
 * Decide los permisos disponibles según el tipo de usuario.
 * Esqueleto sin implementación.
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
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
