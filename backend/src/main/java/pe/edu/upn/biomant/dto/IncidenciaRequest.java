package pe.edu.upn.biomant.dto;
import jakarta.validation.constraints.*;
import pe.edu.upn.biomant.entity.Prioridad;
public record IncidenciaRequest(@NotNull Long equipoId,
 @NotBlank @Size(min=10,max=500) String descripcion,
 @NotNull Prioridad prioridad,@NotBlank @Size(max=100) String reportadoPor) {}
