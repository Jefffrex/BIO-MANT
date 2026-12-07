package pe.edu.upn.biomant.controller;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.upn.biomant.dto.*;
import pe.edu.upn.biomant.entity.*;
import pe.edu.upn.biomant.service.IncidenciaService;
import java.util.List;
@RestController @RequestMapping("/api")
public class IncidenciaController {
 private final IncidenciaService service;
 public IncidenciaController(IncidenciaService s){service=s;}
 @GetMapping("/incidencias")
 public List<IncidenciaResponse> listar(@RequestParam(required=false) EstadoIncidencia estado,
  @RequestParam(required=false) Prioridad prioridad,@RequestParam(required=false) Long equipoId){
  return service.listar(estado,prioridad,equipoId).stream().map(IncidenciaResponse::from).toList();
 }
 @GetMapping("/incidencias/{id}") public IncidenciaResponse buscar(@PathVariable Long id){return IncidenciaResponse.from(service.buscar(id));}
 @PostMapping("/incidencias") @ResponseStatus(HttpStatus.CREATED)
 public IncidenciaResponse crear(@Valid @RequestBody IncidenciaRequest r){return IncidenciaResponse.from(service.crear(r));}
 @PatchMapping("/incidencias/{id}/seguimiento")
 public IncidenciaResponse seguimiento(@PathVariable Long id,@Valid @RequestBody SeguimientoRequest r){return IncidenciaResponse.from(service.actualizarSeguimiento(id,r));}
 @GetMapping("/equipos/{equipoId}/incidencias")
 public List<IncidenciaResponse> historial(@PathVariable Long equipoId){return service.historialEquipo(equipoId).stream().map(IncidenciaResponse::from).toList();}
}
