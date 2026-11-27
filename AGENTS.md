# Reglas del proyecto

- Lenguaje: Java 17.
- Pruebas: JUnit 5 (junit-jupiter). Nunca modificar una prueba para que pase; si una prueba parece incorrecta, detente y explica el motivo.
- Build: Maven.
- Flujo obligatorio TDD: 1) escribir la prueba que falla, 2) ejecutar y confirmar que falla, 3) escribir el mínimo código para que pase, 4) refactorizar manteniendo todas las pruebas en verde.
- No agregar dependencias fuera de JUnit 5 y Mockito (si se necesita mock).
- Cada clase debe tener Javadoc breve en español.
- No ejecutar comandos destructivos (del, rd, Remove-Item, git reset --hard) sin confirmación.
