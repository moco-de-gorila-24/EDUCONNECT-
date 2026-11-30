/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DTO;

import Entidades.TipoUsuario;
import java.time.LocalDate;

/**
 *
 * @author Jorge
 */
public class UsuarioDTO {

    private String id;
    private String nombre;
    private String correo;
    private String telefono;
    private String passwordHash;
    private LocalDate fechaNacimiento;
    private TipoUsuario tipoUsuario;
    private boolean activo;

    public UsuarioDTO(String id, String nombre, String correo, String telefono, String passwordHash, LocalDate fechaNacimiento, TipoUsuario tipoUsuario, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.passwordHash = passwordHash;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoUsuario = tipoUsuario;
        this.activo = activo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public String getPasswordHash() { return passwordHash; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public TipoUsuario getTipoUsuario() { return tipoUsuario; }
    public boolean isActivo() { return activo; }

    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }
    
    public void setTelefono(String telefono) { 
        this.telefono = telefono; 
    }
    
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
    
    public void setActivo(boolean activo) { 
        this.activo = activo; 
    }
}
