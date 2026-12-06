<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro de Evaluación Emocional</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
<header>
    <div>
        <h1>Registro de Evaluación Emocional</h1>
        <span>Envío mediante formulario HTML con método HTTP POST hacia EvaluacionBienestarServlet</span>
    </div>
    <nav>
        <a href="index.jsp">Inicio</a>
        <a href="evaluacion?action=listar">Panel de Monitoreo</a>
    </nav>
</header>

<div class="container">
    <div class="card">
        <h2>Encuesta Periódica de Estado de Ánimo y Hábitos</h2>
        <p style="margin-bottom: 14px; color: #475569;">
            Complete los datos del joven para calcular el indicador de riesgo emocional y recibir recomendaciones.
        </p>

        <c:if test="${not empty error}">
            <div class="alert-error">${error}</div>
        </c:if>

        <form action="evaluacion" method="POST">
            <div class="form-grid">
                <div class="form-group">
                    <label for="nombreJoven">Nombre completo del joven *</label>
                    <input type="text" id="nombreJoven" name="nombreJoven" placeholder="Ej. Andrés Felipe López" required>
                </div>

                <div class="form-group">
                    <label for="edad">Edad (12 a 28 años) *</label>
                    <input type="number" id="edad" name="edad" min="12" max="28" value="18" required>
                </div>

                <div class="form-group">
                    <label for="municipio">Municipio / Sector *</label>
                    <input type="text" id="municipio" name="municipio" placeholder="Ej. Medellín / Sabaneta" required>
                </div>

                <div class="form-group">
                    <label for="estadoAnimo">Estado de ánimo predominante *</label>
                    <select id="estadoAnimo" name="estadoAnimo" required>
                        <option value="Motivado">Motivado / Tranquilo</option>
                        <option value="Estresado">Estresado</option>
                        <option value="Agotado">Agotado</option>
                        <option value="Ansioso">Ansioso</option>
                        <option value="Triste">Triste</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="nivelEstres">Nivel de estrés percibido (1 a 10) *</label>
                    <input type="number" id="nivelEstres" name="nivelEstres" min="1" max="10" value="5" required>
                </div>

                <div class="form-group">
                    <label for="horasSueno">Horas promedio de sueño diario *</label>
                    <input type="number" id="horasSueno" name="horasSueno" min="1" max="16" value="7" required>
                </div>
            </div>

            <div class="form-group" style="margin-top: 16px;">
                <label for="observaciones">Observaciones o contexto adicional</label>
                <textarea id="observaciones" name="observaciones" rows="3" placeholder="Describa brevemente factores académicos, familiares o sociales..."></textarea>
            </div>

            <div style="margin-top: 20px; display: flex; gap: 12px;">
                <button type="submit" class="btn btn-primary">Registrar y Analizar Riesgo (POST)</button>
                <a href="evaluacion?action=listar" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
