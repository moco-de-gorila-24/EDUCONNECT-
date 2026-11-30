/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.util.Date;

/**
 *
 * @author Jorge
 */
public class Calificacion {
    private final String id;
    private final String entregaId;
    private final String actividadId;
    private final String correoEstudiante;
    private final double calificacion;
    private final String observaciones;
    private final Date fechaCalificacion;
    private final boolean activo;

    public Calificacion(String id, String entregaId, String actividadId, String correoEstudiante, double calificacion, String observaciones, Date fechaCalificacion, boolean activo) {
        this.id = id;
        this.entregaId = entregaId;
        this.actividadId = actividadId;
        this.correoEstudiante = correoEstudiante;
        this.calificacion = calificacion;
        this.observaciones = observaciones;
        this.fechaCalificacion = fechaCalificacion;
        this.activo = activo;
    }

    public String getId() {
        return id;
    }

    public String getEntregaId() {
        return entregaId;
    }

    public String getActividadId() {
        return actividadId;
    }

    public String getCorreoEstudiante() {
        return correoEstudiante;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public Date getFechaCalificacion() {
        return fechaCalificacion;
    }

    public boolean isActivo() {
        return activo;
    }
}