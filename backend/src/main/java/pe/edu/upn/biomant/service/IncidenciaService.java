package pe.edu.upn.biomant.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upn.biomant.dto.*;
import pe.edu.upn.biomant.entity.*;
import pe.edu.upn.biomant.exception.*;
import pe.edu.upn.biomant.repository.*;
import java.time.LocalDateTime;
import java.util.List;

@Service @Transactional
public class IncidenciaService {
 private final IncidenciaRepository incidencias; private final EquipoRepository equipos;
 public IncidenciaService(IncidenciaRepository i,EquipoRepository e){incidencias=i;equipos=e;}
 @Transactional(readOnly=true)
 public List<Incidencia> listar(EstadoIncidencia estado,Prioridad prioridad,Long equipoId){
  return incidencias.findAll().stream()
   .filter(i->estado==null||i.getEstado()==estado)
   .filter(i->prioridad==null||i.getPrioridad()==prioridad)
   .filter(i->equipoId==null||i.getEquipo().getId().equals(equipoId))
   .sorted((a,b)->b.getFechaReporte().compareTo(a.getFechaReporte())).toList();
 }
 @Transactional(readOnly=true)
 public Incidencia buscar(Long id){return incidencias.findById(id).orElseThrow(()->new ResourceNotFoundException("No existe la incidencia solicitada."));}
 public Incidencia crear(IncidenciaRequest r){
  EquipoBiomedico equipo=equipos.findById(r.equipoId()).orElseThrow(()->new ResourceNotFoundException("El equipo seleccionado no existe."));
  Incidencia i=new Incidencia();i.setEquipo(equipo);i.setDescripcion(r.descripcion().trim());i.setPrioridad(r.prioridad());
  i.setReportadoPor(r.reportadoPor().trim());i.setEstado(EstadoIncidencia.REPORTADA);i.setFechaReporte(LocalDateTime.now());
  return incidencias.save(i);
 }
 public Incidencia actualizarSeguimiento(Long id,SeguimientoRequest r){
  Incidencia i=buscar(id);
  if(i.getEstado()==EstadoIncidencia.RESUELTA)throw new ConflictException("La incidencia ya está resuelta y no admite cambios.");
  if(r.estado()==EstadoIncidencia.EN_ATENCION){
   if(r.tecnicoAsignado()==null||r.tecnicoAsignado().isBlank())throw new ConflictException("Indique el técnico responsable.");
   i.setTecnicoAsignado(r.tecnicoAsignado().trim());i.setEstado(EstadoIncidencia.EN_ATENCION);return incidencias.save(i);
  }
  if(r.estado()==EstadoIncidencia.RESUELTA){
   if(i.getEstado()!=EstadoIncidencia.EN_ATENCION)throw new ConflictException("Primero debe iniciar la atención.");
   if(r.diagnostico()==null||r.diagnostico().isBlank()||r.accionCorrectiva()==null||r.accionCorrectiva().isBlank())
    throw new ConflictException("Para resolver, registre diagnóstico y acción correctiva.");
   if(r.tecnicoAsignado()!=null&&!r.tecnicoAsignado().isBlank())i.setTecnicoAsignado(r.tecnicoAsignado().trim());
   i.setDiagnostico(r.diagnostico().trim());i.setAccionCorrectiva(r.accionCorrectiva().trim());
   i.setFechaResolucion(LocalDateTime.now());i.setEstado(EstadoIncidencia.RESUELTA);return incidencias.save(i);
  }
  throw new ConflictException("La transición solicitada no está permitida.");
 }
 @Transactional(readOnly=true)
 public List<Incidencia> historialEquipo(Long equipoId){
  if(!equipos.existsById(equipoId))throw new ResourceNotFoundException("No existe el equipo solicitado.");
  return incidencias.findByEquipoIdOrderByFechaReporteDesc(equipoId);
 }
}
