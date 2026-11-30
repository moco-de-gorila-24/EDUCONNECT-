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
    boolean registrar(Entrega entrega);
    Optional<Entrega> buscarPorId(String id);
    Optional<Entrega> buscarPorActividadYEstudiante(String actividadId, String correoEstudiante);
    List<Entrega> consultarPorActividad(String actividadId);
    List<Entrega> consultarPorEstudiante(String correoEstudiante);
    List<Entrega> consultarTodas();
    boolean actualizar(Entrega entrega);
    boolean eliminar(String id);
}
