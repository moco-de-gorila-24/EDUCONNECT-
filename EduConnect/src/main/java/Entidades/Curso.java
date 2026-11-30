/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Jorge
 */
public class Curso {
    private final String id;
    private final String nombre;
    private final String descripcion;
    private final String areaAcademica;
    private final String periodoEscolar;
    private final String profesorId;
    private final boolean activo;

    /**
     * Crea un curso con todos sus datos. La clase es inmutable: una vez
     * creada, sus valores no se pueden modificar.
     *
     * @param id identificador único del curso.
     * @param nombre nombre del curso.
     * @param descripcion descripción del curso.
     * @param areaAcademica área académica a la que pertenece el curso.
     * @param periodoEscolar periodo escolar en que se imparte el curso.
     * @param profesorId identificador del profesor que imparte el curso.
     * @param activo indica si el curso está activo.
     */
    public Curso(String id, String nombre, String descripcion, String areaAcademica, String periodoEscolar, String profesorId, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.areaAcademica = areaAcademica;
        this.periodoEscolar = periodoEscolar;
        this.profesorId = profesorId;
        this.activo = activo;
    }

    /**
     * Obtiene el identificador del curso.
     *
     * @return identificador único del curso.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el nombre del curso.
     *
     * @return nombre del curso.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la descripción del curso.
     *
     * @return descripción del curso.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene el área académica del curso.
     *
     * @return área académica a la que pertenece el curso.
     */
    public String getAreaAcademica() {
        return areaAcademica;
    }

    /**
     * Obtiene el periodo escolar del curso.
     *
     * @return periodo escolar en que se imparte el curso.
     */
    public String getPeriodoEscolar() {
        return periodoEscolar;
    }

    /**
     * Obtiene el identificador del profesor que imparte el curso.
     *
     * @return identificador del profesor.
     */
    public String getProfesorId() {
        return profesorId;
    }

    /**
     * Indica si el curso está activo.
     *
     * @return {@code true} si el curso está activo; {@code false} en caso
     * contrario.
     */
    public boolean isActivo() {
        return activo;
    }
}
