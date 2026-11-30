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
public class EntregaDTO {

    private String id;
    private String actividadId;
    private String correoEstudiante;
    private String tipo;
    private String contenido;
    private Date fechaHoraEntrega;
    private boolean activo;

    public EntregaDTO(String id, String actividadId, String correoEstudiante, String tipo, String contenido, Date fechaHoraEntrega, boolean activo) {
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

    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setActividadId(String actividadId) {
        this.actividadId = actividadId;
    }
    
    public void setCorreoEstudiante(String correoEstudiante) {
        this.correoEstudiante = correoEstudiante;
    }
    
    public void setTipo(String tipo) { 
        this.tipo = tipo; 
    }
    
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    
    public void setFechaHoraEntrega(Date fechaHoraEntrega) {
        this.fechaHoraEntrega = fechaHoraEntrega;
    }
    
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }
}
