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
    boolean registrar(Calificacion calificacion);
    Optional<Calificacion> buscarPorId(String id);
    Optional<Calificacion> buscarPorEntrega(String entregaId);
    List<Calificacion> consultarPorEstudiante(String correoEstudiante);
    List<Calificacion> consultarTodas();
    boolean actualizar(Calificacion calificacion);
    boolean eliminar(String id);
}
