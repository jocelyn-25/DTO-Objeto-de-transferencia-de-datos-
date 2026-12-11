package universidad.dto;

import java.util.List;

/** DTO: solo transporta lo que la pantalla de kárdex necesita. Inmutable y sin lógica de negocio. */
public record EstudianteDTO(String matricula, String nombreCompleto,
                            List<String> materias, double promedio) {
    public EstudianteDTO {
        materias = List.copyOf(materias); // copia defensiva
    }
}
