package mx.escuela.control.servicio;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas del contrato de {@link PoliticaPermisos}.
 */
class PoliticaPermisosTest {

    private PoliticaPermisos politica;

    @BeforeEach
    void setUp() {
        politica = new PoliticaPermisos();
    }

    @Test
    void administradorTieneTodosLosPermisos() {
        for (Permiso permiso : Permiso.values()) {
            assertTrue(politica.tienePermiso(TipoUsuario.ADMINISTRADOR, permiso),
                    "El administrador debería tener el permiso " + permiso);
        }
    }

    @Test
    void profesorNoPuedeCrearUsuario() {
        assertFalse(politica.tienePermiso(TipoUsuario.PROFESOR, Permiso.CREAR_USUARIO));
    }

    @Test
    void alumnoSoloPuedeConsultarCalificacionesEInscribirseAMateria() {
        for (Permiso permiso : Permiso.values()) {
            boolean esperado = permiso == Permiso.CONSULTAR_CALIFICACIONES
                    || permiso == Permiso.INSCRIBIRSE_MATERIA;
            assertEquals(esperado, politica.tienePermiso(TipoUsuario.ALUMNO, permiso),
                    "Resultado inesperado para el permiso " + permiso);
        }
    }
}
