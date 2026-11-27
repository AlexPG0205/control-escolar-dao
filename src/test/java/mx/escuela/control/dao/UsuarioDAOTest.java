package mx.escuela.control.dao;

import mx.escuela.control.modelo.Permiso;
import mx.escuela.control.modelo.TipoUsuario;
import mx.escuela.control.modelo.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas del contrato de {@link UsuarioDAO}.
 */
class UsuarioDAOTest {

    private UsuarioDAO dao;

    @BeforeEach
    void setUp() {
        dao = new UsuarioDAO();
    }

    @Test
    void guardarUsuarioYRecuperarloPorId() {
        Usuario usuario = new Usuario(1, "Ana Lopez", "ana@escuela.mx", TipoUsuario.ALUMNO);

        dao.guardar(usuario);

        Optional<Usuario> encontrado = dao.buscarPorId(1);
        assertTrue(encontrado.isPresent());
        assertEquals(1, encontrado.get().getId());
        assertEquals("Ana Lopez", encontrado.get().getNombre());
        assertEquals("ana@escuela.mx", encontrado.get().getCorreo());
        assertEquals(TipoUsuario.ALUMNO, encontrado.get().getTipo());
    }

    @Test
    void buscarPorIdInexistenteDevuelveOptionalVacio() {
        Optional<Usuario> encontrado = dao.buscarPorId(99);

        assertTrue(encontrado.isEmpty());
    }

    @Test
    void eliminarUsuarioLoQuitaDeLaLista() {
        Usuario usuario = new Usuario(1, "Ana Lopez", "ana@escuela.mx", TipoUsuario.ALUMNO);
        dao.guardar(usuario);

        dao.eliminar(1);

        assertTrue(dao.buscarPorId(1).isEmpty());
        assertTrue(dao.listarTodos().isEmpty());
    }

    @Test
    void administradorTieneTodosLosPermisos() {
        dao.guardar(new Usuario(1, "Admin", "admin@escuela.mx", TipoUsuario.ADMINISTRADOR));

        for (Permiso permiso : Permiso.values()) {
            assertTrue(dao.tienePermiso(1, permiso),
                    "El administrador debería tener el permiso " + permiso);
        }
    }

    @Test
    void profesorPuedeCalificarYConsultarCalificacionesPeroNoGestionarUsuarios() {
        dao.guardar(new Usuario(2, "Profesor", "profesor@escuela.mx", TipoUsuario.PROFESOR));

        assertTrue(dao.tienePermiso(2, Permiso.CALIFICAR));
        assertTrue(dao.tienePermiso(2, Permiso.CONSULTAR_CALIFICACIONES));
        assertFalse(dao.tienePermiso(2, Permiso.CREAR_USUARIO));
        assertFalse(dao.tienePermiso(2, Permiso.ELIMINAR_USUARIO));
    }

    @Test
    void alumnoSoloPuedeConsultarCalificacionesEInscribirseAMateria() {
        dao.guardar(new Usuario(3, "Alumno", "alumno@escuela.mx", TipoUsuario.ALUMNO));

        for (Permiso permiso : Permiso.values()) {
            boolean esperado = permiso == Permiso.CONSULTAR_CALIFICACIONES
                    || permiso == Permiso.INSCRIBIRSE_MATERIA;
            assertEquals(esperado, dao.tienePermiso(3, permiso),
                    "Resultado inesperado para el permiso " + permiso);
        }
    }

    @Test
    void verificarPermisoSobreUsuarioInexistenteLanzaIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> dao.tienePermiso(999, Permiso.CALIFICAR));
    }

    @Test
    void guardarUsuarioConCorreoDuplicadoLanzaIllegalStateException() {
        dao.guardar(new Usuario(1, "Ana Lopez", "ana@escuela.mx", TipoUsuario.ALUMNO));
        Usuario duplicado = new Usuario(2, "Ana Lopez 2", "ana@escuela.mx", TipoUsuario.PROFESOR);

        assertThrows(IllegalStateException.class, () -> dao.guardar(duplicado));
    }
}
