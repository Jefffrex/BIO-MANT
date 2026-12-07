package pe.edu.upn.biomant.dto;
import java.time.LocalDateTime;
import pe.edu.upn.biomant.entity.*;
public record EquipoResponse(Long id,String codigo,String nombre,String categoria,String marca,
 String modelo,String ubicacion,EstadoEquipo estado,LocalDateTime fechaRegistro) {
 public static EquipoResponse from(EquipoBiomedico e){return new EquipoResponse(e.getId(),e.getCodigo(),e.getNombre(),e.getCategoria(),e.getMarca(),e.getModelo(),e.getUbicacion(),e.getEstado(),e.getFechaRegistro());}
}
