/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.Entrega;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Jorge
 */
public interface IEntregaDAO {
    /**
     * Registra una nueva entrega. No se registra si los datos son inválidos o
     * si el estudiante ya tiene una entrega para la misma actividad.
     *
     * @param entrega entrega que se desea registrar.
     * @return {@code true} si la entrega fue registrada; {@code false} en caso
     * contrario.
     */
    boolean registrar(Entrega entrega);

    /**
     * Busca una entrega activa por su identificador.
     *
     * @param id identificador de la entrega.
     * @return un {@link Optional} con la entrega si existe y está activa;
     * vacío en caso contrario.
     */
    Optional<Entrega> buscarPorId(String id);

    /**
     * Busca la entrega activa de un estudiante para una actividad específica.
     *
     * @param actividadId identificador de la actividad.
     * @param correoEstudiante correo del estudiante.
     * @return un {@link Optional} con la entrega si existe y está activa;
     * vacío en caso contrario.
     */
    Optional<Entrega> buscarPorActividadYEstudiante(String actividadId, String correoEstudiante);

    /**
     * Consulta las entregas activas de una actividad.
     *
     * @param actividadId identificador de la actividad.
     * @return lista de entregas activas de la actividad; vacía si no hay
     * ninguna.
     */
    List<Entrega> consultarPorActividad(String actividadId);

    /**
     * Consulta las entregas activas realizadas por un estudiante.
     *
     * @param correoEstudiante correo del estudiante.
     * @return lista de entregas activas del estudiante; vacía si no hay
     * ninguna.
     */
    List<Entrega> consultarPorEstudiante(String correoEstudiante);

    /**
     * Consulta todas las entregas activas registradas.
     *
     * @return lista de todas las entregas activas; vacía si no hay ninguna.
     */
    List<Entrega> consultarTodas();

    /**
     * Actualiza los datos de una entrega activa existente.
     *
     * @param entrega entrega con los datos actualizados; su id identifica la
     * entrega a modificar.
     * @return {@code true} si la entrega fue actualizada; {@code false} si los
     * datos son inválidos o no existe.
     */
    boolean actualizar(Entrega entrega);

    /**
     * Elimina lógicamente una entrega, marcándola como inactiva.
     *
     * @param id identificador de la entrega a eliminar.
     * @return {@code true} si la entrega fue eliminada; {@code false} si no
     * existe.
     */
    boolean eliminar(String id);
}
