/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import java.util.Date;

/**
 *
 * @author Jorge
 */
public class CalificacionDTO {

    private String id;
    private String entregaId;
    private String actividadId;
    private String correoEstudiante;
    private double calificacion;
    private String observaciones;
    private Date fechaCalificacion;
    private boolean activo;

    public CalificacionDTO(String id, String entregaId, String actividadId, String correoEstudiante, double calificacion, String observaciones, Date fechaCalificacion, boolean activo) {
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

    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setEntregaId(String entregaId) {
        this.entregaId = entregaId;
    }
    
    public void setActividadId(String actividadId) {
        this.actividadId = actividadId;
    }
    
    public void setCorreoEstudiante(String correoEstudiante) {
        this.correoEstudiante = correoEstudiante;
    }
    
    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public void setFechaCalificacion(Date fechaCalificacion) {
        this.fechaCalificacion = fechaCalificacion;
    }
    
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }
}
