package com.sena.bienestar.servlet;

import com.sena.bienestar.dao.EvaluacionBienestarDAO;
import com.sena.bienestar.model.EvaluacionBienestar;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet controlador principal del modulo de Evaluacion y Monitoreo de Bienestar Juvenil.
 * Implementa metodos doGet (consulta, filtrado y navegacion) y doPost (registro de formulario HTML).
 *
 * @author Sebastian Gutierrez - Ficha 3336215
 */
@WebServlet(name = "EvaluacionBienestarServlet", urlPatterns = {"/evaluacion"})
public class EvaluacionBienestarServlet extends HttpServlet {

    /**
     * Procesa peticiones HTTP GET:
     * - action=listar (o por defecto): consulta registros y aplica filtro opcional por nivel de riesgo.
     * - action=nuevo: redirige al formulario JSP de registro emocional.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("nuevo".equalsIgnoreCase(action)) {
            request.getRequestDispatcher("/registro-evaluacion.jsp").forward(request, response);
            return;
        }

        String filtroRiesgo = request.getParameter("riesgo");
        if (filtroRiesgo == null || filtroRiesgo.isBlank()) {
            filtroRiesgo = "TODOS";
        }

        List<EvaluacionBienestar> lista = EvaluacionBienestarDAO.filtrarPorRiesgo(filtroRiesgo);

        request.setAttribute("evaluaciones", lista);
        request.setAttribute("filtroActivo", filtroRiesgo);
        request.setAttribute("totalAlto", EvaluacionBienestarDAO.contarPorRiesgo("ALTO"));
        request.setAttribute("totalMedio", EvaluacionBienestarDAO.contarPorRiesgo("MEDIO"));
        request.setAttribute("totalBajo", EvaluacionBienestarDAO.contarPorRiesgo("BAJO"));

        request.getRequestDispatcher("/panel-monitoreo.jsp").forward(request, response);
    }

    /**
     * Procesa peticiones HTTP POST provenientes del formulario HTML de encuesta emocional:
     * Valida datos, ejecuta el algoritmo de deteccion de riesgo y persiste el registro.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombreJoven = request.getParameter("nombreJoven");
        String edadStr = request.getParameter("edad");
        String municipio = request.getParameter("municipio");
        String estadoAnimo = request.getParameter("estadoAnimo");
        String nivelEstresStr = request.getParameter("nivelEstres");
        String horasSuenoStr = request.getParameter("horasSueno");
        String observaciones = request.getParameter("observaciones");

        // Validacion basica del lado del servidor
        if (nombreJoven == null || nombreJoven.trim().isEmpty()
                || edadStr == null || municipio == null || estadoAnimo == null) {
            request.setAttribute("error", "Por favor complete todos los campos obligatorios del formulario.");
            request.getRequestDispatcher("/registro-evaluacion.jsp").forward(request, response);
            return;
        }

        try {
            int edad = Integer.parseInt(edadStr);
            int nivelEstres = Integer.parseInt(nivelEstresStr);
            int horasSueno = Integer.parseInt(horasSuenoStr);

            if (edad < 12 || edad > 28) {
                request.setAttribute("error", "La edad debe estar en el rango juvenil (12 a 28 anos).");
                request.getRequestDispatcher("/registro-evaluacion.jsp").forward(request, response);
                return;
            }

            EvaluacionBienestar nuevaEvaluacion = new EvaluacionBienestar(
                    0,
                    nombreJoven.trim(),
                    edad,
                    municipio.trim(),
                    estadoAnimo.trim(),
                    nivelEstres,
                    horasSueno,
                    observaciones != null ? observaciones.trim() : "Sin observaciones adicionales."
            );

            EvaluacionBienestarDAO.guardar(nuevaEvaluacion);

            request.setAttribute("evaluacionCreada", nuevaEvaluacion);
            request.setAttribute("mensajeExito", "Evaluacion emocional registrada y analizada correctamente.");
            request.getRequestDispatcher("/resultado-bienestar.jsp").forward(request, response);

        } catch (NumberFormatException ex) {
            request.setAttribute("error", "Los campos numericos (edad, estres, horas de sueno) tienen un formato invalido.");
            request.getRequestDispatcher("/registro-evaluacion.jsp").forward(request, response);
        }
    }
}
