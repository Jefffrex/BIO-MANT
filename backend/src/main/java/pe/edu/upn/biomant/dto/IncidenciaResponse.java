package pe.edu.upn.biomant.dto;
import java.time.LocalDateTime;
import pe.edu.upn.biomant.entity.*;
public record IncidenciaResponse(Long id,Long equipoId,String equipoCodigo,String equipoNombre,
 LocalDateTime fechaReporte,String descripcion,Prioridad prioridad,EstadoIncidencia estado,
 String reportadoPor,String tecnicoAsignado,String diagnostico,String accionCorrectiva,LocalDateTime fechaResolucion) {
 public static IncidenciaResponse from(Incidencia i){return new IncidenciaResponse(i.getId(),i.getEquipo().getId(),i.getEquipo().getCodigo(),i.getEquipo().getNombre(),i.getFechaReporte(),i.getDescripcion(),i.getPrioridad(),i.getEstado(),i.getReportadoPor(),i.getTecnicoAsignado(),i.getDiagnostico(),i.getAccionCorrectiva(),i.getFechaResolucion());}
}
