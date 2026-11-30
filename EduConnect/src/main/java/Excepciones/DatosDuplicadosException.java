/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepciones;

/**
 * Excepción verificada que se lanza cuando se intenta registrar o actualizar
 * un dato que debe ser único y ya existe (por ejemplo, un correo
 * electrónico repetido).
 * @author Jorge
 */
public class DatosDuplicadosException extends Exception {
    /**
     * Crea la excepción con un mensaje que describe qué dato está duplicado.
     *
     * @param mensaje descripción del error.
     */
    public DatosDuplicadosException(String mensaje) {
        super(mensaje);
    }
}
