# Correcciones incluidas en esta versión

## 1. Restricciones CHECK de MySQL
La base existente acepta las etiquetas `Reportada`, `En atención`, `Resuelta`, `Baja`, `Media`, `Alta` y `Crítica`. Java mantiene los enums `REPORTADA`, `EN_ATENCION`, `RESUELTA`, `BAJA`, `MEDIA`, `ALTA` y `CRITICA` para la API. Se agregaron `EstadoIncidenciaConverter` y `PrioridadConverter` para traducir entre ambos formatos.

No es necesario borrar tablas, quitar CHECK ni recrear la base de datos existente.

## 2. Carga inicial idempotente
El inicializador ya no se detiene solo porque exista algún equipo. Ahora busca los equipos demo por código y agrega únicamente los que falten. Luego busca las incidencias por descripción y agrega solo las faltantes. Así puede completar una carga interrumpida sin duplicar los datos demo.

## 3. Pruebas
Se agregaron pruebas unitarias para los dos convertidores y se amplió la prueba de integración para comprobar 20 equipos y 10 incidencias iniciales, además del endpoint de salud, la validación de descripción y el registro válido.

## 4. Conservación de datos
La configuración sigue usando `spring.jpa.hibernate.ddl-auto=update`. No se incluye ningún script DROP ni un borrado automático de la base. La aplicación trabaja con la base `biomant_db` existente.
