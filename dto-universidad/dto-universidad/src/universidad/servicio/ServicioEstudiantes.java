package universidad.servicio;

import java.util.List;
import java.util.Map;
import universidad.dto.EstudianteDTO;
import universidad.ensamblador.EnsambladorEstudiante;
import universidad.modelo.Estudiante;
import universidad.modelo.Materia;

/** Servicio con datos ficticios en memoria; entrega DTOs, nunca entidades. */
public class ServicioEstudiantes {
    private final EnsambladorEstudiante ensamblador = new EnsambladorEstudiante();
    private final Map<String, Estudiante> registros = Map.of("A001",
            new Estudiante("A001", "Ana", "López Ruiz", "ana@universidad.example", "hash-ficticio",
                    List.of(new Materia("Patrones de Diseño", 9.0), new Materia("Bases de Datos", 8.0))));

    public EstudianteDTO consultarKardex(String matricula) {
        Estudiante estudiante = registros.get(matricula);
        if (estudiante == null) {
            throw new IllegalArgumentException("No existe la matrícula: " + matricula);
        }
        return ensamblador.aDTO(estudiante);
    }
}
