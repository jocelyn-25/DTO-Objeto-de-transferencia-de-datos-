package universidad.ensamblador;

import universidad.dto.EstudianteDTO;
import universidad.modelo.Estudiante;
import universidad.modelo.Materia;

/** Convierte la entidad en DTO; es el único punto que conoce ambos formatos. */
public class EnsambladorEstudiante {
    public EstudianteDTO aDTO(Estudiante e) {
        double promedio = e.materias().stream()
                .mapToDouble(Materia::calificacion).average().orElse(0);
        return new EstudianteDTO(e.matricula(), e.nombre() + " " + e.apellidos(),
                e.materias().stream().map(Materia::nombre).toList(), promedio);
    }
}
