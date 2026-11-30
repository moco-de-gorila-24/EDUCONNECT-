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

    /**
     * Crea una calificación con todos sus datos. La clase es inmutable: una
     * vez creada, sus valores no se pueden modificar.
     *
     * @param id identificador único de la calificación.
     * @param entregaId identificador de la entrega calificada.
     * @param actividadId identificador de la actividad a la que pertenece la
     * entrega.
     * @param correoEstudiante correo del estudiante calificado.
     * @param calificacion calificación obtenida.
     * @param observaciones comentarios u observaciones del profesor.
     * @param fechaCalificacion fecha en que se asignó la calificación.
     * @param activo indica si la calificación está activa.
     */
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

    /**
     * Obtiene el identificador de la calificación.
     *
     * @return identificador único de la calificación.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el identificador de la entrega calificada.
     *
     * @return identificador de la entrega.
     */
    public String getEntregaId() {
        return entregaId;
    }

    /**
     * Obtiene el identificador de la actividad asociada a la calificación.
     *
     * @return identificador de la actividad.
     */
    public String getActividadId() {
        return actividadId;
    }

    /**
     * Obtiene el correo del estudiante calificado.
     *
     * @return correo del estudiante.
     */
    public String getCorreoEstudiante() {
        return correoEstudiante;
    }

    /**
     * Obtiene la calificación obtenida.
     *
     * @return calificación asignada.
     */
    public double getCalificacion() {
        return calificacion;
    }

    /**
     * Obtiene las observaciones del profesor sobre la entrega.
     *
     * @return observaciones de la calificación.
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * Obtiene la fecha en que se asignó la calificación.
     *
     * @return fecha de calificación.
     */
    public Date getFechaCalificacion() {
        return fechaCalificacion;
    }

    /**
     * Indica si la calificación está activa.
     *
     * @return {@code true} si la calificación está activa; {@code false} en
     * caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }
}