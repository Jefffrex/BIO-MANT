package pe.edu.upn.biomant.dto;
import jakarta.validation.constraints.*;
import pe.edu.upn.biomant.entity.EstadoIncidencia;
public record SeguimientoRequest(@NotNull EstadoIncidencia estado,
 @Size(max=100) String tecnicoAsignado,@Size(max=1000) String diagnostico,
 @Size(max=1000) String accionCorrectiva) {}
