/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import java.time.LocalDate;

/**
 *
 * @author Jorge
 */
public class Usuario {
    private final String id;
    private final String nombre;
    private final String correo;
    private final String telefono;
    private final String passwordHash;
    private final LocalDate fechaNacimiento;
    private final TipoUsuario tipoUsuario;
    private final boolean activo;

    /**
     * Crea un usuario con todos sus datos. La clase es inmutable: una vez
     * creada, sus valores no se pueden modificar.
     *
     * @param id identificador único del usuario.
     * @param nombre nombre completo del usuario.
     * @param correo correo electrónico del usuario.
     * @param telefono teléfono del usuario.
     * @param passwordHash hash de la contraseña del usuario.
     * @param fechaNacimiento fecha de nacimiento del usuario.
     * @param tipoUsuario tipo de usuario (estudiante o profesor).
     * @param activo indica si el usuario está activo.
     */
    public Usuario(String id, String nombre, String correo, String telefono, String passwordHash, LocalDate fechaNacimiento, TipoUsuario tipoUsuario, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.passwordHash = passwordHash;
        this.fechaNacimiento = fechaNacimiento;
        this.tipoUsuario = tipoUsuario;
        this.activo = activo;
    }

    /**
     * Obtiene el identificador del usuario.
     *
     * @return identificador único del usuario.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return nombre completo del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el correo electrónico del usuario.
     *
     * @return correo del usuario.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Obtiene el teléfono del usuario.
     *
     * @return teléfono del usuario.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene el hash de la contraseña del usuario.
     *
     * @return hash de la contraseña (no la contraseña en texto plano).
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Obtiene la fecha de nacimiento del usuario.
     *
     * @return fecha de nacimiento.
     */
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Obtiene el tipo de usuario.
     *
     * @return tipo de usuario (estudiante o profesor).
     */
    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    /**
     * Indica si el usuario está activo.
     *
     * @return {@code true} si el usuario está activo; {@code false} en caso
     * contrario.
     */
    public boolean isActivo() {
        return activo;
    }
}
