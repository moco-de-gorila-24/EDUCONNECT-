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
    private String nombreArchivo;
    private byte[] archivo;
    private Date fechaHoraEntrega;
    private boolean activo;

    public EntregaDTO() {
    }

    public EntregaDTO(String id, String actividadId, String correoEstudiante, String tipo, String contenido, String nombreArchivo, byte[] archivo, Date fechaHoraEntrega, boolean activo) {
        this.id = id;
        this.actividadId = actividadId;
        this.correoEstudiante = correoEstudiante;
        this.tipo = tipo;
        this.contenido = contenido;
        this.nombreArchivo = nombreArchivo;
        this.archivo = archivo != null ? archivo.clone() : null;
        this.fechaHoraEntrega = fechaHoraEntrega;
        this.activo = activo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getActividadId() {
        return actividadId;
    }

    public void setActividadId(String actividadId) {
        this.actividadId = actividadId;
    }

    public String getCorreoEstudiante() {
        return correoEstudiante;
    }

    public void setCorreoEstudiante(String correoEstudiante) {
        this.correoEstudiante = correoEstudiante;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public byte[] getArchivo() {
        return archivo != null ? archivo.clone() : null;
    }

    public void setArchivo(byte[] archivo) {
        this.archivo = archivo != null ? archivo.clone() : null;
    }

    public Date getFechaHoraEntrega() {
        return fechaHoraEntrega;
    }

    public void setFechaHoraEntrega(Date fechaHoraEntrega) {
        this.fechaHoraEntrega = fechaHoraEntrega;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}