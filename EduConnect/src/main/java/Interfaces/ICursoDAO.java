/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.Curso;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Jorge
 */
public interface ICursoDAO {/**
 * Registra un nuevo curso.
 *
 * @param curso curso que se desea registrar.
 * @return {@code true} si el curso fue registrado; {@code false} en caso
 * contrario.
 */
boolean registrar(Curso curso);

    /**
     * Busca un curso activo por su identificador.
     *
     * @param id identificador del curso.
     * @return un {@link Optional} con el curso si existe y está activo; vacío
     * en caso contrario.
     */
    Optional<Curso> buscarPorId(String id);

    /**
     * Consulta los cursos activos que imparte un profesor.
     *
     * @param profesorId identificador del profesor.
     * @return lista de cursos activos del profesor; vacía si no hay ninguno.
     */
    List<Curso> consultarPorProfesor(String profesorId);

    /**
     * Consulta todos los cursos activos registrados.
     *
     * @return lista de todos los cursos activos; vacía si no hay ninguno.
     */
    List<Curso> consultarTodos();

    /**
     * Actualiza los datos de un curso existente.
     *
     * @param curso curso con los datos actualizados; su id identifica el curso
     * a modificar.
     * @return {@code true} si el curso fue actualizado; {@code false} si no
     * existe.
     */
    boolean actualizar(Curso curso);

    /**
     * Elimina lógicamente un curso, marcándolo como inactivo.
     *
     * @param id identificador del curso a eliminar.
     * @return {@code true} si el curso fue eliminado; {@code false} si no
     * existe.
     */
    boolean eliminar(String id);
}
