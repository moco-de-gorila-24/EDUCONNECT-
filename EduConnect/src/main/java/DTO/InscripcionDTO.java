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
public class InscripcionDTO {

    private String id;
    private String estudianteId;
    private String cursoId;
    private Date fechaInscripcion;
    private boolean activo;

    public InscripcionDTO(String id, String estudianteId, String cursoId, Date fechaInscripcion, boolean activo) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.cursoId = cursoId;
        this.fechaInscripcion = fechaInscripcion;
        this.activo = activo;
    }

    public String getId() { 
        return id; 
    }
    
    public String getEstudianteId() { 
        return estudianteId; 
    }
    
    public String getCursoId() { 
        return cursoId; 
    }
    
    public Date getFechaInscripcion() { 
        return fechaInscripcion; 
    }
    
    public boolean isActivo() { 
        return activo; 
    }

    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setEstudianteId(String estudianteId) {
        this.estudianteId = estudianteId;
    }
    
    public void setCursoId(String cursoId) { 
        this.cursoId = cursoId; 
    }
    
    public void setFechaInscripcion(Date fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
    
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }
}
