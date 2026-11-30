/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.Inscripcion;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Jorge
 */
public interface IInscripcionDAO {
    /**
     * Inscribe a un estudiante en un curso. No se inscribe si el estudiante ya
     * tiene una inscripción activa en ese curso.
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId      identificador del curso.
     * @return {@code true} si la inscripción fue creada; {@code false} si el
     * estudiante ya estaba inscrito en el curso.
     */
    boolean inscribir(String estudianteId, String cursoId);

    /**
     * Verifica si un estudiante tiene una inscripción activa en un curso.
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId      identificador del curso.
     * @return {@code true} si existe una inscripción activa; {@code false} en
     * caso contrario.
     */
    boolean estaInscrito(String estudianteId, String cursoId);

    /**
     * Consulta las inscripciones activas de un estudiante.
     *
     * @param estudianteId identificador del estudiante.
     * @return lista de inscripciones activas del estudiante; vacía si no hay
     * ninguna.
     */
    
    /**
    * Da de baja a un estudiante del curso si el curso pertenece al profesor indicado.
    *
    * @param estudianteCorreo correo del estudiante inscrito.
    * @param cursoId identificador del curso.
    * @param profesorCorreo correo del profesor que solicita la baja.
    * @return true si se canceló la inscripción; false si no procede o no existe.
    */
   boolean darDeBajaAlumno(String estudianteCorreo, String cursoId, String profesorCorreo);
    
    List<Inscripcion> consultarPorEstudiante(String estudianteId);

    /**
     * Consulta las inscripciones activas de un curso.
     *
     * @param cursoId identificador del curso.
     * @return lista de inscripciones activas del curso; vacía si no hay
     * ninguna.
     */
    List<Inscripcion> consultarPorCurso(String cursoId);

    /**
     * Busca una inscripción activa por su identificador.
     *
     * @param id identificador de la inscripción.
     * @return un Optional con la inscripción si existe y está activa;
     * vacío en caso contrario.
     */
    Optional<Inscripcion> buscarPorId(String id);

    /**
     * Cancela lógicamente la inscripción activa de un estudiante en un curso,
     * marcándola como inactiva.
     *
     * @param estudianteId identificador del estudiante.
     * @param cursoId      identificador del curso.
     * @return true si la inscripción fue cancelada; false si
     * no existe una inscripción activa.
     */
    boolean cancelarInscripcion(String estudianteId, String cursoId);
}
