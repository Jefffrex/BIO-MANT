# BIO-MANT Backend

API REST con Java 21, Spring Boot, Spring Data JPA y MySQL 8.4.

## Ejecutar en Windows PowerShell
Desde esta carpeta:

```powershell
$env:DB_USERNAME = "root"
$secure = Read-Host "Introduce tu contraseña actual de MySQL" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password
mvn spring-boot:run
```

Servidor: `http://localhost:8080`  
Salud: `http://localhost:8080/api/health`

Pruebas automatizadas (utilizan H2 en memoria):

```powershell
mvn test
```

Los convertidores de JPA mantienen los enums de la API en mayúsculas y guardan en MySQL las etiquetas compatibles con las restricciones CHECK de estado y prioridad. El inicializador completa los equipos e incidencias demo faltantes sin duplicarlos.
