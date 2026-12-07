package pe.edu.upn.biomant.dto;
import jakarta.validation.constraints.*;
import pe.edu.upn.biomant.entity.EstadoEquipo;
public record EquipoRequest(@NotBlank @Size(max=20) String codigo,
 @NotBlank @Size(max=100) String nombre,@NotBlank @Size(max=80) String categoria,
 @Size(max=80) String marca,@Size(max=80) String modelo,
 @NotBlank @Size(max=120) String ubicacion,EstadoEquipo estado) {}
