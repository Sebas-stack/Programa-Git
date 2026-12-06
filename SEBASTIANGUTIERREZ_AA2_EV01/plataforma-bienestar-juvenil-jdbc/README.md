# Plataforma de Monitoreo de Bienestar Juvenil — Módulo JDBC (CRUD)

**Evidencia:** GA7-220501096-AA2-EV01  
**Aprendiz:** Sebastián Gutiérrez  
**Ficha:** 3336215  
**Repositorio GitHub:** https://github.com/Sebas-stack/Programa-Git

## Descripción
Módulo desarrollado en **Java (Maven)** con conexión directa a base de datos **MySQL** mediante **JDBC (`Connection`, `PreparedStatement`, `ResultSet`)**, implementando las operaciones completas de **inserción (`INSERT`)**, **consulta (`SELECT`)**, **actualización (`UPDATE`)** y **eliminación (`DELETE`)** bajo estándares de codificación Java (`PascalCase` para clases, `camelCase` para métodos/variables, `UPPER_SNAKE_CASE` para constantes y paquetes en minúsculas).

## Estructura del Proyecto
- `pom.xml`: Dependencia oficial `mysql-connector-j` y configuración de compilación Maven.
- `database/bienestar_juvenil.sql`: Script DDL/DML para crear la base de datos `bienestar_juvenil_db` y la tabla `evaluaciones_bienestar`.
- `src/main/java/com/sena/bienestar/config/ConexionDB.java`: Gestión de conexión JDBC con `DriverManager`.
- `src/main/java/com/sena/bienestar/model/EvaluacionBienestar.java`: Modelo de dominio y lógica de cálculo de riesgo emocional.
- `src/main/java/com/sena/bienestar/dao/EvaluacionBienestarDAO.java`: Operaciones CRUD con consultas parametrizadas (`PreparedStatement`).
- `src/main/java/com/sena/bienestar/app/PrincipalBienestarJDBC.java`: Interfaz de consola interactiva para ejecutar y validar cada operación CRUD.

## Pasos de Ejecución
1. Ejecutar el script `database/bienestar_juvenil.sql` en MySQL Server / MySQL Workbench.
2. Verificar las credenciales en `ConexionDB.java` (`USUARIO_DB`, `CONTRASENA_DB`).
3. Ejecutar `mvn compile exec:java` o correr la clase `PrincipalBienestarJDBC` desde NetBeans, IntelliJ IDEA o Eclipse.
