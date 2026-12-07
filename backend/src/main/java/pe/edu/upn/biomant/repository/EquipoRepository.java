package pe.edu.upn.biomant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upn.biomant.entity.EquipoBiomedico;
import java.util.Optional;
public interface EquipoRepository extends JpaRepository<EquipoBiomedico,Long>{
 boolean existsByCodigoIgnoreCase(String codigo);
 Optional<EquipoBiomedico> findByCodigoIgnoreCase(String codigo);
}
