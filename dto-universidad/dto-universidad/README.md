# Patrón DTO (Objeto de Transferencia de Datos): kárdex universitario

## Problema
La entidad `Estudiante` guarda correo y hash de contraseña. Enviarla completa al cliente expone datos y lo acopla al modelo interno.

## Solución
`ServicioEstudiantes` devuelve un `EstudianteDTO` con solo matrícula, nombre completo, materias y promedio. `EnsambladorEstudiante` hace la conversión. Los datos son ficticios y no se usa red.

## Limitación
Agrega clases y mapeo: si cambia un dato visible hay que actualizar DTO y ensamblador. En un sistema muy pequeño puede ser excesivo. El DTO tampoco sustituye la autorización.

## Estructura
```
src/universidad/{modelo, dto, ensamblador, servicio, cliente}
pruebas/PruebasDTO.java
docs/flujo_agentico.md
docs/uml/clases.svg, secuencia.svg
docs/infografia_patron.png
```

## Ejecutar (JDK 17 o superior, Linux/macOS/Git Bash)
```
javac -encoding UTF-8 -d bin $(find src pruebas -name "*.java")
java -cp bin universidad.cliente.Principal
java -cp bin PruebasDTO
```
