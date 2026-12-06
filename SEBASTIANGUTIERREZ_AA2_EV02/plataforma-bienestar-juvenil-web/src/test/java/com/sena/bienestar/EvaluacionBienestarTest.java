package com.sena.bienestar;

import com.sena.bienestar.dao.EvaluacionBienestarDAO;
import com.sena.bienestar.model.EvaluacionBienestar;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias del modulo de evaluacion y deteccion de riesgo emocional.
 */
public class EvaluacionBienestarTest {

    @Test
    public void testDeteccionRiesgoAlto() {
        EvaluacionBienestar ev = new EvaluacionBienestar(
                1, "Prueba Riesgo Alto", 17, "Medellin", "Ansioso", 9, 4, "Prueba unitaria"
        );
        assertEquals("ALTO", ev.getNivelRiesgo());
    }

    @Test
    public void testDeteccionRiesgoBajo() {
        EvaluacionBienestar ev = new EvaluacionBienestar(
                2, "Prueba Riesgo Bajo", 20, "Sabaneta", "Motivado", 2, 8, "Prueba unitaria"
        );
        assertEquals("BAJO", ev.getNivelRiesgo());
    }

    @Test
    public void testPersistenciaDAO() {
        int totalInicial = EvaluacionBienestarDAO.listarTodos().size();
        EvaluacionBienestarDAO.guardar(
                new EvaluacionBienestar(0, "Laura Perez", 18, "Marinilla", "Estresado", 6, 6, "Test DAO")
        );
        assertEquals(totalInicial + 1, EvaluacionBienestarDAO.listarTodos().size());
    }
}
