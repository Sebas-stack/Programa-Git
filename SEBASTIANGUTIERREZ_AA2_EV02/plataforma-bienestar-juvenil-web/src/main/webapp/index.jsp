<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Plataforma de Monitoreo de Bienestar Juvenil</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<header>
    <div>
        <h1>Plataforma de Monitoreo de Bienestar Juvenil</h1>
        <span>Evidencia GA7-220501096-AA2-EV02 | Aprendiz: Sebastián Gutiérrez (Ficha 3336215)</span>
    </div>
    <nav>
        <a href="evaluacion?action=nuevo">Nueva Evaluación (POST)</a>
        <a href="evaluacion?action=listar">Panel de Monitoreo (GET)</a>
    </nav>
</header>

<div class="container">
    <div class="card">
        <h2>Módulo Web de Registro y Detección de Patrones de Riesgo Emocional</h2>
        <p style="margin: 12px 0;">
            Bienvenido al módulo web desarrollado bajo arquitectura <strong>Java EE / Jakarta Servlets + JSP</strong>.
            Este componente permite registrar encuestas periódicas de estado emocional, evaluar factores de estrés y sueño,
            clasificar automáticamente el nivel de riesgo (<strong>BAJO, MEDIO, ALTO</strong>) y generar recomendaciones personalizadas.
        </p>
        <div style="margin-top: 20px; display: flex; gap: 12px;">
            <a class="btn btn-primary" href="evaluacion?action=nuevo">Diligenciar Encuesta Emocional</a>
            <a class="btn btn-secondary" href="evaluacion?action=listar">Consultar Panel de Resultados</a>
        </div>
    </div>
</div>

<footer>
    SENA - Tecnólogo en Análisis y Desarrollo de Software | Sebastián Gutiérrez - Medellín, Antioquia
</footer>
</body>
</html>
