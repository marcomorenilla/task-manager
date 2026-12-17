package com.mmorenilladev.taskmanager.exceptions;

/**
 * Excepción que se lanza cuando el tamaño de la página no es válido.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class PageSizeException extends RuntimeException {

    /**
     * Constructor de la excepción.
     * 
     * @param message
     */
    public PageSizeException(String message) {
        super(message);
    }
}
