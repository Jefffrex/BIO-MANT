USE biomant_db;
SHOW TABLES;

SELECT COUNT(*) AS total_equipos FROM equipos_biomedicos;
SELECT COUNT(*) AS total_incidencias FROM incidencias;

SELECT estado, COUNT(*) AS total
FROM incidencias
GROUP BY estado
ORDER BY estado;

SELECT prioridad, COUNT(*) AS total
FROM incidencias
GROUP BY prioridad
ORDER BY prioridad;
