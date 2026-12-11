import java.util.Arrays;
import universidad.dto.EstudianteDTO;
import universidad.servicio.ServicioEstudiantes;

public class PruebasDTO {
    static void verificar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError("FALLÓ: " + nombre);
        System.out.println("OK: " + nombre);
    }

    public static void main(String[] args) {
        var servicio = new ServicioEstudiantes();
        var dto = servicio.consultarKardex("A001");
        verificar(dto.nombreCompleto().equals("Ana López Ruiz"), "nombre completo");
        verificar(dto.promedio() == 8.5, "promedio");
        verificar(Arrays.stream(EstudianteDTO.class.getRecordComponents())
                .noneMatch(c -> c.getName().contains("Contrasena") || c.getName().equals("correo")),
                "no expone datos sensibles");
        try {
            dto.materias().add("otra");
            verificar(false, "inmutabilidad");
        } catch (UnsupportedOperationException e) {
            verificar(true, "inmutabilidad");
        }
        try {
            servicio.consultarKardex("X999");
            verificar(false, "matrícula inexistente");
        } catch (IllegalArgumentException e) {
            verificar(true, "matrícula inexistente");
        }
    }
}
