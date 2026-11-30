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
public class Inscripcion {
    private final String id;
    private final String estudianteId;
    private final String cursoId;
    private final Date fechaInscripcion;
    private final boolean activo;

    /**
     * Crea una inscripción con todos sus datos. La clase es inmutable: una
     * vez creada, sus valores no se pueden modificar.
     *
     * @param id identificador único de la inscripción.
     * @param estudianteId identificador del estudiante inscrito.
     * @param cursoId identificador del curso en el que se inscribe.
     * @param fechaInscripcion fecha en que se realizó la inscripción.
     * @param activo indica si la inscripción está activa.
     */
    public Inscripcion(String id, String estudianteId, String cursoId, Date fechaInscripcion, boolean activo) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.cursoId = cursoId;
        this.fechaInscripcion = fechaInscripcion;
        this.activo = activo;
    }

    /**
     * Obtiene el identificador de la inscripción.
     *
     * @return identificador único de la inscripción.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el identificador del estudiante inscrito.
     *
     * @return identificador del estudiante.
     */
    public String getEstudianteId() {
        return estudianteId;
    }

    /**
     * Obtiene el identificador del curso de la inscripción.
     *
     * @return identificador del curso.
     */
    public String getCursoId() {
        return cursoId;
    }

    /**
     * Obtiene la fecha en que se realizó la inscripción.
     *
     * @return fecha de inscripción.
     */
    public Date getFechaInscripcion() {
        return fechaInscripcion;
    }

    /**
     * Indica si la inscripción está activa.
     *
     * @return {@code true} si la inscripción está activa; {@code false} en
     * caso contrario.
     */
    public boolean isActivo() {
        return activo;
    }
}