/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

/**
 *
 * @author Jorge
 */
public class Actividad {
    private String id;
    private String idCurso;
    private String titulo;
    private String descripcion;
    private String fechaPublicacion;
    private String fechaLimite;
    private double puntuacionMaxima;
    private boolean activo;

    /**
     * Crea una actividad con todos sus datos.
     *
     * @param id identificador único de la actividad.
     * @param idCurso identificador del curso al que pertenece.
     * @param titulo título de la actividad.
     * @param descripcion descripción de la actividad.
     * @param fechaPublicacion fecha de publicación de la actividad.
     * @param fechaLimite fecha límite de entrega.
     * @param puntuacionMaxima puntuación máxima que se puede obtener.
     * @param activo indica si la actividad está activa.
     */
    public Actividad(String id, String idCurso, String titulo, String descripcion, String fechaPublicacion, String fechaLimite, double puntuacionMaxima, boolean activo) {
        this.id = id;
        this.idCurso = idCurso;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaPublicacion = fechaPublicacion;
        this.fechaLimite = fechaLimite;
        this.puntuacionMaxima = puntuacionMaxima;
        this.activo = activo;
    }


    /**
     * Obtiene el identificador de la actividad.
     *
     * @return identificador único de la actividad.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el identificador del curso al que pertenece la actividad.
     *
     * @return identificador del curso.
     */
    public String getIdCurso() {
        return idCurso;
    }

    /**
     * Obtiene el título de la actividad.
     *
     * @return título de la actividad.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtiene la descripción de la actividad.
     *
     * @return descripción de la actividad.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene la fecha de publicación de la actividad.
     *
     * @return fecha de publicación.
     */
    public String getFechaPublicacion() {
        return fechaPublicacion;
    }

    /**
     * Obtiene la fecha límite de entrega de la actividad.
     *
     * @return fecha límite de entrega.
     */
    public String getFechaLimite() {
        return fechaLimite;
    }

    /**
     * Obtiene la puntuación máxima de la actividad.
     *
     * @return puntuación máxima que se puede obtener.
     */
    public double getPuntuacionMaxima() {
        return puntuacionMaxima;
    }

    /**
     * Indica si la actividad está activa.
     *
     * @return {@code true} si la actividad está activa; {@code false} en caso
     * contrario.
     */
    public boolean isActivo() {
        return activo;
    }

    /**
     * Establece el identificador del curso al que pertenece la actividad.
     *
     * @param idCurso nuevo identificador del curso.
     */
    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
    }

    /**
     * Establece el título de la actividad.
     *
     * @param titulo nuevo título de la actividad.
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Establece la descripción de la actividad.
     *
     * @param descripcion nueva descripción de la actividad.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Establece la fecha de publicación de la actividad.
     *
     * @param fechaPublicacion nueva fecha de publicación.
     */
    public void setFechaPublicacion(String fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    /**
     * Establece la fecha límite de entrega de la actividad.
     *
     * @param fechaLimite nueva fecha límite de entrega.
     */
    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    /**
     * Establece la puntuación máxima de la actividad.
     *
     * @param puntuacionMaxima nueva puntuación máxima.
     */
    public void setPuntuacionMaxima(double puntuacionMaxima) {
        this.puntuacionMaxima = puntuacionMaxima;
    }

    /**
     * Establece si la actividad está activa.
     *
     * @param activo {@code true} para activarla; {@code false} para
     * desactivarla.
     */
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
