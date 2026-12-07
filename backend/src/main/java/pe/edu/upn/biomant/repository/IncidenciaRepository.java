package pe.edu.upn.biomant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upn.biomant.entity.Incidencia;
import java.util.List;
public interface IncidenciaRepository extends JpaRepository<Incidencia,Long>{
 List<Incidencia> findByEquipoIdOrderByFechaReporteDesc(Long equipoId);
}
