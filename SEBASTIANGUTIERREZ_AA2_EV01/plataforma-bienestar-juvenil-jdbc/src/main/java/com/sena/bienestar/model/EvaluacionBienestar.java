package com.sena.bienestar.model;

/**
 * Entidad de dominio que representa el perfil emocional y registro de evaluacion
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
    private int nivelEstres;
    private int horasSueno;
    private String nivelRiesgo;
    private String observaciones;

    public EvaluacionBienestar() {
    }

    public EvaluacionBienestar(String nombreJoven, int edad, String municipio,
                               String estadoAnimo, int nivelEstres, int horasSueno, String observaciones) {
        this.nombreJoven = nombreJoven;
        this.edad = edad;
        this.municipio = municipio;
        this.estadoAnimo = estadoAnimo;
        this.nivelEstres = nivelEstres;
        this.horasSueno = horasSueno;
        this.observaciones = observaciones;
        calcularNivelRiesgo();
    }

    public EvaluacionBienestar(int id, String nombreJoven, int edad, String municipio,
                               String estadoAnimo, int nivelEstres, int horasSueno,
                               String nivelRiesgo, String observaciones) {
        this.id = id;
        this.nombreJoven = nombreJoven;
        this.edad = edad;
        this.municipio = municipio;
        this.estadoAnimo = estadoAnimo;
        this.nivelEstres = nivelEstres;
        this.horasSueno = horasSueno;
        this.nivelRiesgo = nivelRiesgo;
        this.observaciones = observaciones;
    }

    /**
     * Calcula automaticamente el indicador de riesgo emocional (BAJO, MEDIO, ALTO).
     */
    public final void calcularNivelRiesgo() {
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
        } else if (puntajeRiesgo >= 4) {
            this.nivelRiesgo = "MEDIO";
        } else {
            this.nivelRiesgo = "BAJO";
        }
    }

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

    public String getNivelRiesgo() { return nivelRiesgo; }
    public void setNivelRiesgo(String nivelRiesgo) { this.nivelRiesgo = nivelRiesgo; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public String toString() {
        return String.format("ID: %d | Joven: %s (%d anos) | Municipio: %s | Animo: %s | Estres: %d/10 | Sueno: %dh | Riesgo: %s | Obs: %s",
                id, nombreJoven, edad, municipio, estadoAnimo, nivelEstres, horasSueno, nivelRiesgo, observaciones);
    }
}
