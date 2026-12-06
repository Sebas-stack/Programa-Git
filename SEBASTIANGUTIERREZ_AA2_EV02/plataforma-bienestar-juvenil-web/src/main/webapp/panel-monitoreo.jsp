<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel de Monitoreo de Bienestar Juvenil</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<header>
    <div>
        <h1>Panel de Monitoreo y Detección de Riesgos</h1>
        <span>Consulta y filtrado dinámico mediante método HTTP GET</span>
    </div>
    <nav>
        <a href="index.jsp">Inicio</a>
        <a href="evaluacion?action=nuevo">+ Nueva Evaluación</a>
    </nav>
</header>

<div class="container">
    <div class="kpi-grid">
        <div class="kpi kpi-alto">
            <h3>Riesgo Alto</h3>
            <p style="font-size: 1.8rem; font-weight: bold;">${totalAlto}</p>
        </div>
        <div class="kpi kpi-medio">
            <h3>Riesgo Medio</h3>
            <p style="font-size: 1.8rem; font-weight: bold;">${totalMedio}</p>
        </div>
        <div class="kpi kpi-bajo">
            <h3>Riesgo Bajo</h3>
            <p style="font-size: 1.8rem; font-weight: bold;">${totalBajo}</p>
        </div>
    </div>

    <div class="card">
        <div style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 12px;">
            <h2>Historial de Evaluaciones Registradas</h2>
            <!-- Formulario HTML con metodo GET para filtrar por nivel de riesgo -->
            <form action="evaluacion" method="GET" style="display: flex; gap: 8px; align-items: center;">
                <input type="hidden" name="action" value="listar">
                <label for="riesgo"><strong>Filtrar por riesgo:</strong></label>
                <select name="riesgo" id="riesgo" style="padding: 8px; border-radius: 6px; border: 1px solid #cbd5e1;">
                    <option value="TODOS" ${filtroActivo == 'TODOS' ? 'selected' : ''}>Todos</option>
                    <option value="ALTO" ${filtroActivo == 'ALTO' ? 'selected' : ''}>Alto</option>
                    <option value="MEDIO" ${filtroActivo == 'MEDIO' ? 'selected' : ''}>Medio</option>
                    <option value="BAJO" ${filtroActivo == 'BAJO' ? 'selected' : ''}>Bajo</option>
                </select>
                <button type="submit" class="btn btn-primary">Filtrar (GET)</button>
            </form>
        </div>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Joven</th>
                    <th>Edad</th>
                    <th>Municipio</th>
                    <th>Estado de Ánimo</th>
                    <th>Estrés / Sueño</th>
                    <th>Nivel de Riesgo</th>
                    <th>Recomendación</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="ev" items="${evaluaciones}">
                    <tr>
                        <td>#${ev.id}</td>
                        <td><strong>${ev.nombreJoven}</strong><br><small style="color:#64748b;">${ev.fechaRegistro}</small></td>
                        <td>${ev.edad} años</td>
                        <td>${ev.municipio}</td>
                        <td>${ev.estadoAnimo}</td>
                        <td>Estrés: ${ev.nivelEstres}/10<br>Sueño: ${ev.horasSueno}h</td>
                        <td><span class="badge badge-${ev.nivelRiesgo}">${ev.nivelRiesgo}</span></td>
                        <td>${ev.recomendacion}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
