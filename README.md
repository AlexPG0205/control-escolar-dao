# control-escolar-dao

DAO de control escolar que administra usuarios con roles **ADMINISTRADOR**, **PROFESOR** y
**ALUMNO**, y una política de permisos que determina qué acciones puede realizar cada rol.

## Contenido

- `mx.escuela.control.modelo`: `Usuario`, `TipoUsuario` y `Permiso`.
- `mx.escuela.control.dao.UsuarioDAO`: almacenamiento en memoria de usuarios y control de
  correos duplicados.
- `mx.escuela.control.servicio.PoliticaPermisos`: decisión de permisos según el tipo de
  usuario.

## Requisitos

- JDK 17 o superior.
- Maven.

## Cómo ejecutar las pruebas

```bash
mvn test
```

Los resultados de la última ejecución de referencia están en
[`docs/evidencia_mvn_test.txt`](docs/evidencia_mvn_test.txt).

## Flujo TDD seguido

El desarrollo siguió el ciclo **rojo, verde, refactor**:

1. **Rojo**: se escribieron primero las pruebas y se confirmó que fallaban.
2. **Verde**: se implementó el código mínimo para que las pruebas pasaran.
3. **Refactor**: se limpió el código sin cambiar el comportamiento, manteniendo las
   pruebas en verde.

Cada fase quedó registrada en el historial de Git:

| Funcionalidad | Rojo | Verde | Refactor |
|---------------|------|-------|----------|
| `UsuarioDAO` | `046ca52` | `3f7b1d9` | `ecdbf7e` |
| `PoliticaPermisos` | `418daa5` | `eafc57e` | `d720bba` |

> En el caso de `UsuarioDAO`, el commit rojo (`046ca52`) se confirmó después de verificar
> el esqueleto con `mvn test` y comprobar que las pruebas fallaban como se esperaba.

## Documentación

- [Bitácora de prompts](docs/BITACORA_PROMPTS.md)
- [Export completo de la sesión](docs/sesion_opencode.md)
