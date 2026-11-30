/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.Actividad;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de acceso a datos para las actividades de un curso.
 * @author Jorge
 */
public interface IActividadDAO {
    /**
     * Registra una nueva actividad.
     *
     * @param actividad actividad que se desea registrar.
     * @return true si la actividad fue registrada, false en
     * caso contrario.
     */
    boolean registrar(Actividad actividad);

    /**
     * Busca una actividad activa por su identificador.
     *
     * @param id identificador de la actividad.
     * @return un Optional con la actividad si existe y está activa,
     * vacío en caso contrario.
     */
    Optional<Actividad> buscarPorId(String id);

    /**
     * Consulta las actividades activas que pertenecen a un curso.
     *
     * @param idCurso identificador del curso.
     * @return lista de actividades activas del curso; vacía si no hay
     * ninguna.
     */
    List<Actividad> consultarPorCurso(String idCurso);

    /**
     * Consulta todas las actividades activas registradas.
     *
     * @return lista de todas las actividades activas; vacía si no hay
     * ninguna.
     */
    List<Actividad> consultarTodas();

    /**
     * Actualiza los datos de una actividad existente.
     *
     * @param actividad actividad con los datos actualizados; su id identifica
     * la actividad a modificar.
     * @return true si la actividad fue actualizada; false si
     * no existe.
     */
    boolean actualizar(Actividad actividad);

    /**
     * Elimina lógicamente una actividad, marcándola como inactiva.
     *
     * @param id identificador de la actividad a eliminar.
     * @return true si la actividad fue eliminada; false si no
     * existe.
     */
    boolean eliminar(String id);
}
