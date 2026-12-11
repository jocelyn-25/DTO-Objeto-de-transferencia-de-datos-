package universidad.cliente;

import universidad.dto.EstudianteDTO;
import universidad.servicio.ServicioEstudiantes;

/** Cliente: muestra el kárdex usando únicamente el DTO. */
public class Principal {
    public static void main(String[] args) {
        ServicioEstudiantes servicio = new ServicioEstudiantes();
        EstudianteDTO kardex = servicio.consultarKardex("A001");
        System.out.println("Matrícula: " + kardex.matricula());
        System.out.println("Nombre: " + kardex.nombreCompleto());
        System.out.println("Materias: " + String.join(", ", kardex.materias()));
        System.out.println("Promedio: " + kardex.promedio());
        try {
            servicio.consultarKardex("X999");
        } catch (IllegalArgumentException error) {
            System.out.println("Error controlado: " + error.getMessage());
        }
    }
}
