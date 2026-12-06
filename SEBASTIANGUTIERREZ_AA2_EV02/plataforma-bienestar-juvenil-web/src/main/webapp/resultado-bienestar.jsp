<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado del Análisis de Bienestar</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<header>
    <div>
        <h1>Resultado del Análisis Emocional</h1>
        <span>Respuesta generada desde EvaluacionBienestarServlet (doPost)</span>
    </div>
    <nav>
        <a href="evaluacion?action=nuevo">Nueva Evaluación</a>
        <a href="evaluacion?action=listar">Ver Panel Completo</a>
    </nav>
</header>

<div class="container">
    <div class="card">
        <div class="alert-success">${mensajeExito}</div>
        <h2>Perfil Evaluado: ${evaluacionCreada.nombreJoven}</h2>
        <p style="margin: 10px 0;"><strong>Municipio:</strong> ${evaluacionCreada.municipio} | <strong>Edad:</strong> ${evaluacionCreada.edad} años</p>
        <p style="margin: 10px 0;"><strong>Estado de ánimo reportado:</strong> ${evaluacionCreada.estadoAnimo}</p>
        <p style="margin: 10px 0;"><strong>Nivel de estrés:</strong> ${evaluacionCreada.nivelEstres}/10 | <strong>Horas de sueño:</strong> ${evaluacionCreada.horasSueno} horas</p>
        <p style="margin: 14px 0;">
            <strong>Clasificación de Riesgo Detectada:</strong>
            <span class="badge badge-${evaluacionCreada.nivelRiesgo}">${evaluacionCreada.nivelRiesgo}</span>
        </p>
        <div style="background: #f8fafc; border-left: 4px solid #1d4ed8; padding: 14px; margin-top: 14px;">
            <strong>Recomendación personalizada del sistema:</strong><br>
            ${evaluacionCreada.recomendacion}
        </div>
        <div style="margin-top: 20px;">
            <a class="btn btn-primary" href="evaluacion?action=listar">Ir al Panel de Monitoreo</a>
            <a class="btn btn-secondary" href="evaluacion?action=nuevo">Registrar Otro Joven</a>
        </div>
    </div>
</div>
</body>
</html>
