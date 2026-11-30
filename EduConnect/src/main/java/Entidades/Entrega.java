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
public class Entrega {

    private final String id;
    private final String actividadId;
    private final String correoEstudiante;
    private final String tipo;
    private final String contenido;
    private final Date fechaHoraEntrega;
    private final boolean activo;

    public Entrega(String id, String actividadId, String correoEstudiante, String tipo, String contenido, Date fechaHoraEntrega, boolean activo) {
        this.id = id;
        this.actividadId = actividadId;
        this.correoEstudiante = correoEstudiante;
        this.tipo = tipo;
        this.contenido = contenido;
        this.fechaHoraEntrega = fechaHoraEntrega;
        this.activo = activo;
    }

    public String getId() {
        return id;
    }

    public String getActividadId() {
        return actividadId;
    }

    public String getCorreoEstudiante() {
        return correoEstudiante;
    }

    public String getTipo() {
        return tipo;
    }

    public String getContenido() {
        return contenido;
    }

    public Date getFechaHoraEntrega() {
        return fechaHoraEntrega;
    }

    public boolean isActivo() {
        return activo;
    }
}
