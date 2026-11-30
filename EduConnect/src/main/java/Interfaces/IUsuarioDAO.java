/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaces;

import Entidades.Usuario;
import Excepciones.DatosDuplicadosException;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author ACER
 */
public interface IUsuarioDAO {
    /**
     * Registra un nuevo usuario.
     *
     * @param usuario usuario que se desea registrar.
     * @return {@code true} si el usuario fue registrado.
     * @throws DatosDuplicadosException si ya existe un usuario con el mismo
     * correo.
     */
    boolean registrar(Usuario usuario) throws DatosDuplicadosException;

    /**
     * Busca un usuario activo por su identificador.
     *
     * @param id identificador del usuario.
     * @return un {@link Optional} con el usuario si existe y está activo;
     * vacío en caso contrario.
     */
    Optional<Usuario> buscarPorId(String id);

    /**
     * Busca un usuario activo por su correo electrónico.
     *
     * @param correo correo electrónico del usuario.
     * @return un {@link Optional} con el usuario si existe y está activo;
     * vacío en caso contrario.
     */
    Optional<Usuario> buscarPorCorreo(String correo);

    /**
     * Consulta todos los usuarios activos registrados.
     *
     * @return lista de todos los usuarios activos; vacía si no hay ninguno.
     */
    List<Usuario> consultarTodos();

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param usuario usuario con los datos actualizados; su id identifica al
     * usuario a modificar.
     * @return {@code true} si el usuario fue actualizado; {@code false} si no
     * existe.
     * @throws DatosDuplicadosException si el correo ya pertenece a otro
     * usuario.
     */
    boolean actualizar(Usuario usuario) throws DatosDuplicadosException;

    /**
     * Elimina lógicamente un usuario, marcándolo como inactivo.
     *
     * @param id identificador del usuario a eliminar.
     * @return {@code true} si el usuario fue eliminado; {@code false} si no
     * existe.
     */
    boolean eliminar(String id);
}
