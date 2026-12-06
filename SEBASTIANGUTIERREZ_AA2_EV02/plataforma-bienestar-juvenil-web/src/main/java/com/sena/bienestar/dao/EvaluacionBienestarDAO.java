package com.sena.bienestar.dao;

import com.sena.bienestar.model.EvaluacionBienestar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Capa de acceso a datos (DAO) en memoria con datos semilla iniciales
 * para facilitar pruebas inmediatas del modulo Servlet + JSP.
 */
public class EvaluacionBienestarDAO {

    private static final List<EvaluacionBienestar> REGISTROS = Collections.synchronizedList(new ArrayList<>());
    private static final AtomicInteger SECUENCIA_ID = new AtomicInteger(1);

    static {
        // Registros iniciales de demostracion
        guardar(new EvaluacionBienestar(0, "Camila Restrepo", 17, "Medellin", "Motivado", 3, 8, "Participacion activa en actividades deportivas."));
        guardar(new EvaluacionBienestar(0, "Mateo Cardona", 19, "Sabaneta", "Estresado", 6, 6, "Carga academica alta durante examenes finales."));
        guardar(new EvaluacionBienestar(0, "Valeria Gomez", 16, "Marinilla", "Ansioso", 9, 4, "Dificultad para conciliar el sueno y aislamiento social."));
    }

    public static EvaluacionBienestar guardar(EvaluacionBienestar evaluacion) {
        evaluacion.setId(SECUENCIA_ID.getAndIncrement());
        evaluacion.calcularRiesgoYRecomendacion();
        REGISTROS.add(0, evaluacion);
        return evaluacion;
    }

    public static List<EvaluacionBienestar> listarTodos() {
        synchronized (REGISTROS) {
            return new ArrayList<>(REGISTROS);
        }
    }

    public static List<EvaluacionBienestar> filtrarPorRiesgo(String nivelRiesgo) {
        if (nivelRiesgo == null || nivelRiesgo.isBlank() || "TODOS".equalsIgnoreCase(nivelRiesgo)) {
            return listarTodos();
        }
        synchronized (REGISTROS) {
            return REGISTROS.stream()
                    .filter(e -> e.getNivelRiesgo().equalsIgnoreCase(nivelRiesgo.trim()))
                    .collect(Collectors.toList());
        }
    }

    public static long contarPorRiesgo(String nivelRiesgo) {
        synchronized (REGISTROS) {
            return REGISTROS.stream()
                    .filter(e -> e.getNivelRiesgo().equalsIgnoreCase(nivelRiesgo))
                    .count();
        }
    }
}
