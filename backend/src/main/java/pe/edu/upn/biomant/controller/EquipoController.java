package pe.edu.upn.biomant.controller;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.upn.biomant.dto.*;
import pe.edu.upn.biomant.service.EquipoService;
import java.util.List;
@RestController @RequestMapping("/api/equipos")
public class EquipoController {
 private final EquipoService service;
 public EquipoController(EquipoService s){service=s;}
 @GetMapping public List<EquipoResponse> listar(){return service.listar().stream().map(EquipoResponse::from).toList();}
 @GetMapping("/{id}") public EquipoResponse buscar(@PathVariable Long id){return EquipoResponse.from(service.buscar(id));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public EquipoResponse crear(@Valid @RequestBody EquipoRequest r){return EquipoResponse.from(service.crear(r));}
 @PutMapping("/{id}") public EquipoResponse actualizar(@PathVariable Long id,@Valid @RequestBody EquipoRequest r){return EquipoResponse.from(service.actualizar(id,r));}
}
