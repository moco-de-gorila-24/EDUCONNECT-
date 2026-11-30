/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

/**
 *
 * @author Jorge
 */
public class CursoDTO {

    private String id;
    private String nombre;
    private String descripcion;
    private String areaAcademica;
    private String periodoEscolar;
    private String profesorId;
    private boolean activo;

    public CursoDTO(String id, String nombre, String descripcion, String areaAcademica, String periodoEscolar, String profesorId, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.areaAcademica = areaAcademica;
        this.periodoEscolar = periodoEscolar;
        this.profesorId = profesorId;
        this.activo = activo;
    }

    public String getId() { 
        return id; 
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public String getDescripcion() { 
        return descripcion; 
    }
    
    public String getAreaAcademica() { 
        return areaAcademica; 
    }
    
    public String getPeriodoEscolar() { 
        return periodoEscolar; 
    }
    
    public String getProfesorId() { 
        return profesorId; 
    }
    
    public boolean isActivo() { 
        return activo; 
    }

    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setAreaAcademica(String areaAcademica) {
        this.areaAcademica = areaAcademica;
    }
    
    public void setPeriodoEscolar(String periodoEscolar) {
        this.periodoEscolar = periodoEscolar;
    }
    
    public void setProfesorId(String profesorId) {
        this.profesorId = profesorId;
    }
    
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }
}
