package com.mmorenilladev.taskmanager.exceptions;

/**
 * 
 * Excepción que se lanza cuando no se encuentra una tarea.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class TaskNotFoundException extends RuntimeException {

    /**
     * Constructor para crear una excepción con un mensaje.
     *
     * @param message El mensaje de la excepción.
     */
    public TaskNotFoundException(String message) {
        super(message);
    }

}
