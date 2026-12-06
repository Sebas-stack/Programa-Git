# Plataforma de Monitoreo de Bienestar Juvenil — Módulo Web (Java Servlets + JSP)

**Evidencia:** GA7-220501096-AA2-EV02  
**Aprendiz:** Sebastián Gutiérrez  
**Ficha:** 3336215  
**Repositorio GitHub:** https://github.com/Sebas-stack/Programa-Git

## Descripción
Módulo web desarrollado con **Maven**, **Jakarta Servlets (`doGet` y `doPost`)**, **JSP**, **JSTL** y **HTML5/CSS3**, que implementa el registro de evaluaciones emocionales de jóvenes, cálculo automático de nivel de riesgo (`BAJO`, `MEDIO`, `ALTO`), recomendaciones personalizadas y panel de monitoreo con filtrado dinámico.

## Estructura Maven
- `pom.xml`: Configuración del proyecto WAR y dependencias (`jakarta.servlet-api`, `jstl`, `junit-jupiter`).
- `src/main/java/com/sena/bienestar/model/EvaluacionBienestar.java`: Entidad y lógica de detección de riesgo.
- `src/main/java/com/sena/bienestar/dao/EvaluacionBienestarDAO.java`: Gestión de registros y filtros.
- `src/main/java/com/sena/bienestar/servlet/EvaluacionBienestarServlet.java`: Controlador HTTP con métodos `doGet` y `doPost`.
- `src/main/webapp/`: Vistas `index.jsp`, `registro-evaluacion.jsp`, `panel-monitoreo.jsp`, `resultado-bienestar.jsp` y `css/estilos.css`.
- `src/test/java/com/sena/bienestar/EvaluacionBienestarTest.java`: Pruebas unitarias con JUnit 5.

## Ejecución
1. Abrir el proyecto Maven en NetBeans, IntelliJ IDEA o Eclipse.
2. Ejecutar `mvn clean package` para generar el archivo `.war` y ejecutar las pruebas unitarias.
3. Desplegar en **Apache Tomcat 10+** y acceder a `http://localhost:8080/plataforma-bienestar-juvenil/`.
