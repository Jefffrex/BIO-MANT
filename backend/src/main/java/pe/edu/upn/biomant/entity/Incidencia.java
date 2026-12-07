package pe.edu.upn.biomant.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import pe.edu.upn.biomant.entity.converter.EstadoIncidenciaConverter;
import pe.edu.upn.biomant.entity.converter.PrioridadConverter;
@Entity @Table(name="incidencias")
public class Incidencia {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="equipo_id",nullable=false) private EquipoBiomedico equipo;
 @Column(nullable=false) private LocalDateTime fechaReporte=LocalDateTime.now();
 @Column(nullable=false,length=500) private String descripcion;
 @Convert(converter=PrioridadConverter.class) @Column(nullable=false,length=20) private Prioridad prioridad;
 @Convert(converter=EstadoIncidenciaConverter.class) @Column(nullable=false,length=30) private EstadoIncidencia estado=EstadoIncidencia.REPORTADA;
 @Column(nullable=false,length=100) private String reportadoPor;
 @Column(length=100) private String tecnicoAsignado;
 @Column(columnDefinition="TEXT") private String diagnostico;
 @Column(columnDefinition="TEXT") private String accionCorrectiva;
 private LocalDateTime fechaResolucion;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public EquipoBiomedico getEquipo(){return equipo;} public void setEquipo(EquipoBiomedico v){equipo=v;}
 public LocalDateTime getFechaReporte(){return fechaReporte;} public void setFechaReporte(LocalDateTime v){fechaReporte=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public Prioridad getPrioridad(){return prioridad;} public void setPrioridad(Prioridad v){prioridad=v;}
 public EstadoIncidencia getEstado(){return estado;} public void setEstado(EstadoIncidencia v){estado=v;}
 public String getReportadoPor(){return reportadoPor;} public void setReportadoPor(String v){reportadoPor=v;}
 public String getTecnicoAsignado(){return tecnicoAsignado;} public void setTecnicoAsignado(String v){tecnicoAsignado=v;}
 public String getDiagnostico(){return diagnostico;} public void setDiagnostico(String v){diagnostico=v;}
 public String getAccionCorrectiva(){return accionCorrectiva;} public void setAccionCorrectiva(String v){accionCorrectiva=v;}
 public LocalDateTime getFechaResolucion(){return fechaResolucion;} public void setFechaResolucion(LocalDateTime v){fechaResolucion=v;}
 @PrePersist void alCrear(){if(fechaReporte==null)fechaReporte=LocalDateTime.now();if(estado==null)estado=EstadoIncidencia.REPORTADA;}
}
