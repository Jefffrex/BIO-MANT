package pe.edu.upn.biomant.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upn.biomant.dto.EquipoRequest;
import pe.edu.upn.biomant.entity.*;
import pe.edu.upn.biomant.exception.*;
import pe.edu.upn.biomant.repository.EquipoRepository;
import java.util.List;

@Service @Transactional
public class EquipoService {
 private final EquipoRepository repo;
 public EquipoService(EquipoRepository repo){this.repo=repo;}
 @Transactional(readOnly=true) public List<EquipoBiomedico> listar(){return repo.findAll();}
 @Transactional(readOnly=true) public EquipoBiomedico buscar(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("No existe el equipo solicitado."));}
 public EquipoBiomedico crear(EquipoRequest r){
  if(repo.existsByCodigoIgnoreCase(r.codigo().trim()))throw new ConflictException("Ya existe un equipo con ese código.");
  EquipoBiomedico e=new EquipoBiomedico(); aplicar(e,r); return repo.save(e);
 }
 public EquipoBiomedico actualizar(Long id,EquipoRequest r){
  EquipoBiomedico e=buscar(id);
  repo.findByCodigoIgnoreCase(r.codigo().trim()).filter(x->!x.getId().equals(id))
   .ifPresent(x->{throw new ConflictException("El código pertenece a otro equipo.");});
  aplicar(e,r); return repo.save(e);
 }
 private void aplicar(EquipoBiomedico e,EquipoRequest r){
  e.setCodigo(r.codigo().trim().toUpperCase());e.setNombre(r.nombre().trim());e.setCategoria(r.categoria().trim());
  e.setMarca(r.marca()==null?"":r.marca().trim());e.setModelo(r.modelo()==null?"":r.modelo().trim());
  e.setUbicacion(r.ubicacion().trim());e.setEstado(r.estado()==null?EstadoEquipo.OPERATIVO:r.estado());
 }
}
