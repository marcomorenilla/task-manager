package com.mmorenilladev.taskmanager.exceptions;

/**
 * 
 * UserAlreadyRegisteredException
 * Excepción lanzada cuando un usuario ya está registrado.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 * 
 */
public class UserAlreadyRegisteredException extends RuntimeException {
    /**
     * Constructor de la clase.
     * 
     * @param message
     */
    public UserAlreadyRegisteredException(String message) {
        super(message);
    }

}
