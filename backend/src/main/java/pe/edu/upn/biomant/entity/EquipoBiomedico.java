package pe.edu.upn.biomant.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="equipos_biomedicos")
public class EquipoBiomedico {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=20) private String codigo;
 @Column(nullable=false,length=100) private String nombre;
 @Column(nullable=false,length=80) private String categoria;
 @Column(length=80) private String marca;
 @Column(length=80) private String modelo;
 @Column(nullable=false,length=120) private String ubicacion;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private EstadoEquipo estado=EstadoEquipo.OPERATIVO;
 @Column(nullable=false) private LocalDateTime fechaRegistro=LocalDateTime.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCodigo(){return codigo;} public void setCodigo(String v){codigo=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getCategoria(){return categoria;} public void setCategoria(String v){categoria=v;}
 public String getMarca(){return marca;} public void setMarca(String v){marca=v;}
 public String getModelo(){return modelo;} public void setModelo(String v){modelo=v;}
 public String getUbicacion(){return ubicacion;} public void setUbicacion(String v){ubicacion=v;}
 public EstadoEquipo getEstado(){return estado;} public void setEstado(EstadoEquipo v){estado=v;}
 public LocalDateTime getFechaRegistro(){return fechaRegistro;} public void setFechaRegistro(LocalDateTime v){fechaRegistro=v;}
 @PrePersist void alCrear(){if(fechaRegistro==null)fechaRegistro=LocalDateTime.now();if(estado==null)estado=EstadoEquipo.OPERATIVO;}
}
