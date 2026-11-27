# Bitácora de prompts de la sesión

Registro cronológico de los prompts usados durante la sesión, la acción realizada por el
agente, el resultado de las pruebas y el commit asociado. El orden de los commits es el
real del repositorio (`git log --oneline --reverse`), sin reordenamientos.

## Resumen de commits (orden real)

| Orden | Hash | Mensaje |
|-------|------|---------|
| 1 | `046ca52` | test: pruebas rojas para UsuarioDAO (esqueleto con UnsupportedOperationException) |
| 2 | `3f7b1d9` | feat: implementación mínima de UsuarioDAO |
| 3 | `ecdbf7e` | refactor: limpieza de UsuarioDAO |
| 4 | `418daa5` | test: pruebas rojas para PoliticaPermisos |
| 5 | `eafc57e` | feat: implementación mínima de PoliticaPermisos |
| 6 | `d720bba` | refactor: limpieza de PoliticaPermisos |

> Nota importante: el commit rojo de `UsuarioDAO` (`046ca52`) se confirmó **después** de
> verificar el esqueleto con `mvn test`. Primero las pruebas fallaron por compilación
> (no existía `UsuarioDAO`); luego se creó el esqueleto con `UnsupportedOperationException`
> y se ejecutó `mvn test` para confirmar el rojo esperado (8 pruebas fallando) antes de
> hacer el commit. Ese primer commit también incluyó el andamiaje previo del proyecto
> (pom, modelo, .gitignore), ya que el repositorio aún no tenía commits.

---

## 1. Creación del proyecto Maven

**Prompt:**

```text
Crea un proyecto Maven en Java 17 llamado control-escolar-dao con:
- groupId: mx.escuela.control
- artifactId: control-escolar-dao
- Dependencias de test: junit-jupiter 5.10.x y mockito-core
- Plugin maven-surefire-plugin para ejecutar JUnit 5
- Estructura estándar src/main/java y src/test/java
- Un .gitignore para Java/Maven
No escribas lógica de negocio todavía. Al terminar, ejecuta mvn -q test y confirma que compila.
```

**Qué hizo el agente:** creó `pom.xml` (Java 17, JUnit Jupiter 5.10.2, Mockito 5.11.0,
surefire 3.2.5), `.gitignore` y la estructura `src/main/java` / `src/test/java`.

**Pruebas:** `mvn -q test` terminó con `EXIT=0` (sin pruebas aún).

**Commit asociado:** ninguno en ese momento; el andamiaje se incluyó después en `046ca52`.

---

## 2. Creación del modelo

**Prompt:**

```text
Crea en src/main/java/mx/escuela/control/modelo los siguientes elementos:
- Enum TipoUsuario con valores ADMINISTRADOR, PROFESOR, ALUMNO
- Enum Permiso con valores: CREAR_USUARIO, ELIMINAR_USUARIO, CONSULTAR_USUARIO, CALIFICAR, CONSULTAR_CALIFICACIONES, INSCRIBIRSE_MATERIA
- Clase Usuario con: id (int), nombre (String), correo (String), tipo (TipoUsuario)
Solo atributos, constructor, getters y toString. Sin lógica de permisos.
```

**Qué hizo el agente:** creó `TipoUsuario`, `Permiso` y `Usuario` (atributos, constructor,
getters y `toString`, con Javadoc en español).

**Pruebas:** `mvn -q test` terminó con `EXIT=0`.

**Commit asociado:** ninguno en ese momento; se incluyó después en `046ca52`.

---

## 3. Pruebas rojas de UsuarioDAO

**Prompt:**

```text
Vamos a usar TDD. Escribe SOLO las pruebas JUnit 5 para un DAO llamado UsuarioDAO
(en src/test/java/mx/escuela/control/dao/UsuarioDAOTest.java) que cubran:

1. Guardar un usuario y recuperarlo por id.
2. Recuperar un usuario inexistente devuelve Optional vacío.
3. Eliminar un usuario lo elimina de la lista.
4. Un ADMINISTRADOR tiene todos los permisos.
5. Un PROFESOR puede CALIFICAR y CONSULTAR_CALIFICACIONES, pero NO puede CREAR_USUARIO ni ELIMINAR_USUARIO.
6. Un ALUMNO solo puede CONSULTAR_CALIFICACIONES e INSCRIBIRSE_MATERIA.
7. Verificar permiso sobre un usuario inexistente lanza IllegalArgumentException.
8. Guardar un usuario con correo duplicado lanza IllegalStateException.

Usa la API: guardar(Usuario), buscarPorId(int) -> Optional<Usuario>, eliminar(int),
tienePermiso(int idUsuario, Permiso permiso) -> boolean, listarTodos() -> List<Usuario>.
NO implementes UsuarioDAO todavía. Ejecuta mvn test y confirma que las pruebas fallan
por falta de la clase (fallo esperado).
```

**Qué hizo el agente:** creó `UsuarioDAOTest` con los 8 casos solicitados, sin implementar
`UsuarioDAO`.

**Pruebas:** `mvn test` falló con `EXIT=1` por error de compilación
(`cannot find symbol: class UsuarioDAO`), rojo esperado.

**Commit asociado:** ninguno en ese momento.

---

## 4. Esqueleto de UsuarioDAO

**Prompt:**

```text
Crea únicamente un esqueleto de la clase UsuarioDAO en
src/main/java/mx/escuela/control/dao/UsuarioDAO.java con los métodos de la API:
guardar(Usuario), buscarPorId(int) -> Optional<Usuario>, eliminar(int),
tienePermiso(int idUsuario, Permiso permiso) -> boolean, listarTodos() -> List<Usuario>.
Cada método debe lanzar UnsupportedOperationException. No implementes lógica.
Ejecuta mvn test y confirma que:
1) el proyecto compila sin errores de compilación,
2) las 8 pruebas fallan por UnsupportedOperationException o por aserciones.
Muéstrame el resumen de fallos de Surefire. No modifiques las pruebas.
```

**Qué hizo el agente:** creó el esqueleto de `UsuarioDAO` con todos los métodos lanzando
`UnsupportedOperationException`.

**Pruebas:** compilación correcta; `Tests run: 8, Failures: 1, Errors: 7, Skipped: 0`
(7 errores por `UnsupportedOperationException` y 1 fallo de aserción). Rojo esperado.

**Commit asociado:** ninguno en ese momento. Este rojo verificado es el que respalda el
commit `046ca52`.

---

## 5. Revisión del estado de Git

**Prompt:**

```text
git status
git diff --stat
```

**Qué hizo el agente:** ejecutó ambos comandos. `git status` mostró rama `master` sin
commits y todos los archivos sin rastrear; `git diff --stat` no mostró salida.

**Pruebas:** no aplica.

**Commit asociado:** ninguno.

---

## 6. Commit rojo de UsuarioDAO

**Prompt:**

```text
git add .
git commit -m "test: pruebas rojas para UsuarioDAO (esqueleto con UnsupportedOperationException)"
```

**Qué hizo el agente:** preparó los archivos y intentó el commit. El primer intento falló
porque Git no tenía identidad configurada; se preguntó al usuario cómo proceder.

**Pruebas:** no se ejecutaron en este paso; el rojo ya estaba verificado con `mvn test`
en el paso 4.

**Commit asociado:** `046ca52` (creado tras configurar la identidad en el paso 7).

---

## 7. Configuración de identidad Git

**Prompt:**

```text
Como user.name usa Alejandro Perez y como user.email usa alexpg@live.com
```

**Qué hizo el agente:** configuró la identidad solo para este repositorio
(`git config user.name "Alejandro Perez"` y `git config user.email "alexpg@live.com"`)
y completó el commit pendiente.

**Pruebas:** no aplica.

**Commit asociado:** `046ca52`.

---

## 8. Implementación mínima de UsuarioDAO

**Prompt:**

```text
Implementa UsuarioDAO en src/main/java/mx/escuela/control/dao/UsuarioDAO.java
con almacenamiento en memoria (HashMap para usuarios por id y control de correos).
Escribe solo el código mínimo necesario para que las 8 pruebas de UsuarioDAOTest pasen.
No modifiques ninguna prueba ni agregues métodos que no estén en las pruebas.
Al terminar, ejecuta mvn test, muéstrame el resumen de Surefire y confirma que Tests run: 8, Failures: 0, Errors: 0.
```

**Qué hizo el agente:** implementó `UsuarioDAO` con `HashMap` para usuarios, `HashSet`
para correos, búsqueda con `Optional`, eliminación y verificación de permisos por tipo.

**Pruebas:** `Tests run: 8, Failures: 0, Errors: 0`, `BUILD SUCCESS` (`EXIT=0`).

**Commit asociado:** ninguno en ese momento; se creó en el paso 9.

---

## 9. Commit de implementación de UsuarioDAO

**Prompt:**

```text
git add .
git commit -m "feat: implementación mínima de UsuarioDAO"
```

**Qué hizo el agente:** preparó y confirmó el commit.

**Pruebas:** no se ejecutaron en este paso; las 8 estaban en verde en el paso 8.

**Commit asociado:** `3f7b1d9`.

---

## 10. Refactor de UsuarioDAO

**Prompt:**

```text
Revisa UsuarioDAO y sus pruebas. Refactoriza para eliminar duplicación y mejorar nombres,
sin cambiar el comportamiento. No modifiques las pruebas. Mantén las 8 pruebas en verde
y ejecuta mvn test al final. Muéstrame el resumen de Surefire.
```

**Qué hizo el agente:** centralizó permisos en un `EnumMap`/`EnumSet` inmutable, renombró
campos (`usuarios`, `correosRegistrados`, `usuarioEliminado`) y mantuvo el comportamiento.

**Pruebas:** `Tests run: 8, Failures: 0, Errors: 0`, `BUILD SUCCESS` (`EXIT=0`).

**Commit asociado:** ninguno en ese momento; se creó en el paso 11.

---

## 11. Commit del refactor de UsuarioDAO

**Prompt:**

```text
git commit -m "refactor: limpieza de UsuarioDAO"
```

**Qué hizo el agente:** preparó los cambios y confirmó el commit.

**Pruebas:** no se ejecutaron en este paso; las 8 estaban en verde en el paso 10.

**Commit asociado:** `ecdbf7e`.

---

## 12. Pruebas rojas de PoliticaPermisos

**Prompt:**

```text
Nueva funcionalidad: un servicio PoliticaPermisos en el paquete mx.escuela.control.servicio
que decida permisos según TipoUsuario y Permiso.
Escribe SOLO PoliticaPermisosTest en src/test/java/mx/escuela/control/servicio/ con al menos 3 casos:
ADMINISTRADOR tiene todos los permisos, PROFESOR no puede CREAR_USUARIO,
ALUMNO solo puede CONSULTAR_CALIFICACIONES e INSCRIBIRSE_MATERIA.
Crea un esqueleto de PoliticaPermisos en src/main/java/mx/escuela/control/servicio/
cuyos métodos lancen UnsupportedOperationException. No implementes lógica.
Ejecuta mvn test, confirma que el proyecto compila y que las pruebas nuevas fallan
por UnsupportedOperationException o por aserciones. No modifiques las pruebas existentes de UsuarioDAOTest.
Muéstrame el resumen de Surefire.
```

**Qué hizo el agente:** creó `PoliticaPermisosTest` con 3 casos y el esqueleto de
`PoliticaPermisos` con `tienePermiso(TipoUsuario, Permiso)` lanzando
`UnsupportedOperationException`.

**Pruebas:** compilación correcta; `Tests run: 11, Failures: 0, Errors: 3` (las 3 nuevas
fallan por `UnsupportedOperationException`; `UsuarioDAOTest` sigue en verde). Rojo esperado.

**Commit asociado:** ninguno en ese momento; se creó en el paso 13.

---

## 13. Commit rojo de PoliticaPermisos

**Prompt:**

```text
git add .
git commit -m "test: pruebas rojas para PoliticaPermisos"
```

**Qué hizo el agente:** preparó y confirmó el commit con las pruebas y el esqueleto.

**Pruebas:** no se ejecutaron en este paso; el rojo se verificó en el paso 12.

**Commit asociado:** `418daa5`.

---

## 14. Implementación mínima de PoliticaPermisos

**Prompt:**

```text
Implementa PoliticaPermisos en src/main/java/mx/escuela/control/servicio/ con la lógica
mínima para que las pruebas de PoliticaPermisosTest pasen. No modifiques ninguna prueba
ni agregues métodos que no estén en las pruebas. Ejecuta mvn test y muéstrame el resumen
de Surefire confirmando Tests run: 11, Failures: 0, Errors: 0.
```

**Qué hizo el agente:** implementó `tienePermiso` con un `switch` sobre `TipoUsuario`.

**Pruebas:** `Tests run: 11, Failures: 0, Errors: 0`, `BUILD SUCCESS` (`EXIT=0`).

**Commit asociado:** ninguno en ese momento; se creó en el paso 15.

---

## 15. Commit de implementación de PoliticaPermisos

**Prompt:**

```text
git add .
git commit -m "feat: implementación mínima de PoliticaPermisos"
```

**Qué hizo el agente:** preparó y confirmó el commit.

**Pruebas:** no se ejecutaron en este paso; las 11 estaban en verde en el paso 14.

**Commit asociado:** `eafc57e`.

---

## 16. Refactor de PoliticaPermisos

**Prompt:**

```text
Refactoriza PoliticaPermisos sin cambiar el comportamiento. No modifiques las pruebas.
Ejecuta mvn test y muéstrame el resumen de Surefire confirmando Tests run: 11, Failures: 0, Errors: 0.
```

**Qué hizo el agente:** centralizó los permisos restringidos de PROFESOR y ALUMNO en un
`EnumMap`/`EnumSet` inmutable, manteniendo el acceso total de ADMINISTRADOR.

**Pruebas:** `Tests run: 11, Failures: 0, Errors: 0`, `BUILD SUCCESS` (`EXIT=0`).

**Commit asociado:** ninguno en ese momento; se creó en el paso 17.

---

## 17. Commit del refactor de PoliticaPermisos

**Prompt:**

```text
git add .
git commit -m "refactor: limpieza de PoliticaPermisos"
```

**Qué hizo el agente:** preparó y confirmó el commit.

**Pruebas:** no se ejecutaron en este paso; las 11 estaban en verde en el paso 16.

**Commit asociado:** `d720bba`.

---

## 18. Generación de esta bitácora

**Prompt:**

```text
Genera docs/BITACORA_PROMPTS.md con todos los prompts usados en esta sesión, en orden.
Para cada uno indica qué hizo el agente, si las pruebas pasaron y el hash del commit asociado.
Describe el orden real de los commits, sin reordenarlos. Menciona que el commit rojo de
UsuarioDAO se confirmó después de verificar el esqueleto con mvn test.
```

**Qué hizo el agente:** generó este documento con la cronología de prompts, acciones,
resultados de pruebas y commits.

**Pruebas:** no se ejecutaron en este paso.

**Commit asociado:** `30f5cbb`.

---

## Sesión completa

El export completo de la sesión está en `docs/sesion_opencode.md`.
