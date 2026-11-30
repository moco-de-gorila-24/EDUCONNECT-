/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.Calificacion;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Jorge
 */
public interface ICalificacionDAO {
    /**
     * Registra una nueva calificación. No se registra si los datos son
     * inválidos o si la entrega ya tiene una calificación.
     *
     * @param calificacion calificación que se desea registrar.
     * @return {@code true} si la calificación fue registrada; {@code false} en
     * caso contrario.
     */
    boolean registrar(Calificacion calificacion);

    /**
     * Busca una calificación activa por su identificador.
     *
     * @param id identificador de la calificación.
     * @return un {@link Optional} con la calificación si existe y está activa;
     * vacío en caso contrario.
     */
    Optional<Calificacion> buscarPorId(String id);

    /**
     * Busca la calificación activa asociada a una entrega.
     *
     * @param entregaId identificador de la entrega.
     * @return un {@link Optional} con la calificación si existe y está activa;
     * vacío en caso contrario.
     */
    Optional<Calificacion> buscarPorEntrega(String entregaId);

    /**
     * Consulta las calificaciones activas de un estudiante.
     *
     * @param correoEstudiante correo del estudiante.
     * @return lista de calificaciones activas del estudiante; vacía si no hay
     * ninguna.
     */
    List<Calificacion> consultarPorEstudiante(String correoEstudiante);

    /**
     * Consulta todas las calificaciones activas registradas.
     *
     * @return lista de todas las calificaciones activas; vacía si no hay
     * ninguna.
     */
    List<Calificacion> consultarTodas();

    /**
     * Actualiza los datos de una calificación activa existente.
     *
     * @param calificacion calificación con los datos actualizados; su id
     * identifica la calificación a modificar.
     * @return {@code true} si la calificación fue actualizada; {@code false}
     * si los datos son inválidos o no existe.
     */
    boolean actualizar(Calificacion calificacion);

    /**
     * Elimina lógicamente una calificación, marcándola como inactiva.
     *
     * @param id identificador de la calificación a eliminar.
     * @return {@code true} si la calificación fue eliminada; {@code false} si
     * no existe.
     */
    boolean eliminar(String id);
}
