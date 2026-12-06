package com.sena.bienestar.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Modelo de dominio que representa el registro emocional y la encuesta periodica
 * de un joven dentro de la Plataforma de Monitoreo de Bienestar Juvenil.
 *
 * @author Sebastian Gutierrez - Ficha 3336215
 */
public class EvaluacionBienestar {

    private int id;
    private String nombreJoven;
    private int edad;
    private String municipio;
    private String estadoAnimo;
    private int nivelEstres;      // Escala 1 a 10
    private int horasSueno;       // Horas promedio de sueno
    private String observaciones;
    private String nivelRiesgo;   // BAJO, MEDIO, ALTO
    private String recomendacion;
    private String fechaRegistro;

    public EvaluacionBienestar() {
        this.fechaRegistro = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public EvaluacionBienestar(int id, String nombreJoven, int edad, String municipio,
                               String estadoAnimo, int nivelEstres, int horasSueno, String observaciones) {
        this();
        this.id = id;
        this.nombreJoven = nombreJoven;
        this.edad = edad;
        this.municipio = municipio;
        this.estadoAnimo = estadoAnimo;
        this.nivelEstres = nivelEstres;
        this.horasSueno = horasSueno;
        this.observaciones = observaciones;
        calcularRiesgoYRecomendacion();
    }

    /**
     * Algoritmo de deteccion temprana de patrones de riesgo emocional.
     */
    public final void calcularRiesgoYRecomendacion() {
        int puntajeRiesgo = 0;

        if ("Triste".equalsIgnoreCase(estadoAnimo) || "Ansioso".equalsIgnoreCase(estadoAnimo)) {
            puntajeRiesgo += 3;
        } else if ("Estresado".equalsIgnoreCase(estadoAnimo) || "Agotado".equalsIgnoreCase(estadoAnimo)) {
            puntajeRiesgo += 2;
        }

        if (nivelEstres >= 8) {
            puntajeRiesgo += 4;
        } else if (nivelEstres >= 5) {
            puntajeRiesgo += 2;
        }

        if (horasSueno < 5) {
            puntajeRiesgo += 3;
        } else if (horasSueno < 7) {
            puntajeRiesgo += 1;
        }

        if (puntajeRiesgo >= 7) {
            this.nivelRiesgo = "ALTO";
            this.recomendacion = "Prioridad de acompanamiento psicosocial inmediato, ruta de escucha activa y contacto con orientador.";
        } else if (puntajeRiesgo >= 4) {
            this.nivelRiesgo = "MEDIO";
            this.recomendacion = "Aplicar tecnicas guiadas de regulacion emocional, higiene del sueno y seguimiento semanal.";
        } else {
            this.nivelRiesgo = "BAJO";
            this.recomendacion = "Mantener habitos saludables, actividad fisica y participar en talleres preventivos.";
        }
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreJoven() { return nombreJoven; }
    public void setNombreJoven(String nombreJoven) { this.nombreJoven = nombreJoven; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }

    public String getEstadoAnimo() { return estadoAnimo; }
    public void setEstadoAnimo(String estadoAnimo) { this.estadoAnimo = estadoAnimo; }

    public int getNivelEstres() { return nivelEstres; }
    public void setNivelEstres(int nivelEstres) { this.nivelEstres = nivelEstres; }

    public int getHorasSueno() { return horasSueno; }
    public void setHorasSueno(int horasSueno) { this.horasSueno = horasSueno; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getNivelRiesgo() { return nivelRiesgo; }
    public void setNivelRiesgo(String nivelRiesgo) { this.nivelRiesgo = nivelRiesgo; }

    public String getRecomendacion() { return recomendacion; }
    public void setRecomendacion(String recomendacion) { this.recomendacion = recomendacion; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
