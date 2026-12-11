package universidad.modelo;

import java.util.List;

/** Entidad de dominio: contiene datos sensibles que no deben salir del servidor. */
public record Estudiante(String matricula, String nombre, String apellidos,
                         String correo, String hashContrasena, List<Materia> materias) {
}
