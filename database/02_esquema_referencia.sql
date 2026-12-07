USE biomant_db;

-- Esquema de referencia. Spring Boot crea/actualiza estas tablas mediante JPA.
-- Las etiquetas de prioridad y estado coinciden con los CHECK de MySQL.
CREATE TABLE IF NOT EXISTS equipos_biomedicos (
  id BIGINT NOT NULL AUTO_INCREMENT,
  codigo VARCHAR(20) NOT NULL,
  nombre VARCHAR(100) NOT NULL,
  categoria VARCHAR(80) NOT NULL,
  marca VARCHAR(80),
  modelo VARCHAR(80),
  ubicacion VARCHAR(120) NOT NULL,
  estado VARCHAR(30) NOT NULL,
  fecha_registro DATETIME(6) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_equipo_codigo (codigo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS incidencias (
  id BIGINT NOT NULL AUTO_INCREMENT,
  equipo_id BIGINT NOT NULL,
  fecha_reporte DATETIME(6) NOT NULL,
  descripcion VARCHAR(500) NOT NULL,
  prioridad VARCHAR(20) NOT NULL,
  estado VARCHAR(30) NOT NULL,
  reportado_por VARCHAR(100) NOT NULL,
  tecnico_asignado VARCHAR(100),
  diagnostico TEXT,
  accion_correctiva TEXT,
  fecha_resolucion DATETIME(6),
  PRIMARY KEY (id),
  KEY idx_incidencia_equipo (equipo_id),
  CONSTRAINT fk_incidencia_equipo FOREIGN KEY (equipo_id)
    REFERENCES equipos_biomedicos(id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT chk_incidencia_prioridad
    CHECK (prioridad IN ('Baja', 'Media', 'Alta', 'Crítica')),
  CONSTRAINT chk_incidencia_estado
    CHECK (estado IN ('Reportada', 'En atención', 'Resuelta'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- No es necesario ejecutar este archivo sobre una base ya creada.
-- Para verificar los datos use database/01_verificar_base.sql.
