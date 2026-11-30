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
    private final String nombreArchivo;
    private final byte[] archivo;
    private final Date fechaHoraEntrega;
    private final boolean activo;

    /**
     * Crea una entrega con todos sus datos. La clase es inmutable: una vez
     * creada, sus valores no se pueden modificar.
     *
     * @param id identificador único de la entrega.
     * @param actividadId identificador de la actividad a la que corresponde.
     * @param correoEstudiante correo del estudiante que realizó la entrega.
     * @param tipo tipo de entrega (por ejemplo, "URL").
     * @param contenido contenido de la entrega (por ejemplo, un enlace).
     * @param fechaHoraEntrega fecha y hora en que se realizó la entrega.
     * @param activo indica si la entrega está activa.
     */
    public Entrega(String id, String actividadId, String correoEstudiante, String tipo, String contenido, Date fechaHoraEntrega, boolean activo) {
        this(id, actividadId, correoEstudiante, tipo, contenido, null, null, fechaHoraEntrega, activo);
    }

    // Constructor para almacenar archivos binarios.
    public Entrega(String id, String actividadId, String correoEstudiante, String tipo, String contenido, String nombreArchivo, byte[] archivo, Date fechaHoraEntrega, boolean activo) {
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

    /**
     * Obtiene el identificador de la entrega.
     *
     * @return identificador único de la entrega.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el identificador de la actividad a la que corresponde la
     * entrega.
     *
     * @return identificador de la actividad.
     */
    public String getActividadId() {
        return actividadId;
    }

    /**
     * Obtiene el correo del estudiante que realizó la entrega.
     *
     * @return correo del estudiante.
     */
    public String getCorreoEstudiante() {
        return correoEstudiante;
    }

    /**
     * Obtiene el tipo de la entrega.
     *
     * @return tipo de entrega.
     */
    public String getTipo() {
        return tipo;
    }

    // Para guardar URL.
    public String getContenido() {
        return contenido;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    // Devuelve una copia del arreglo.
    public byte[] getArchivo() {
        return archivo != null ? archivo.clone() : null;
    }

    public Date getFechaHoraEntrega() {
        return fechaHoraEntrega;
    }

    /**
     * Indica si la entrega está activa.
     *
     * @return {@code true} si la entrega está activa; {@code false} en caso
     * contrario.
     */
    public boolean isActivo() {
        return activo;
    }
}