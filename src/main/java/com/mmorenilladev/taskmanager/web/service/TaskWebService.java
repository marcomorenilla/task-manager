package com.mmorenilladev.taskmanager.web.service;

import java.util.List;

import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskStatus;

/**
 * 
 * TaskWebService
 * 
 * Servicio para manipular el front de las tareas
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

public interface TaskWebService {

    /**
     * Obtiene las tareas por su estado.
     * 
     * @param status
     * @return
     */
    List<Task> findByStatus(TaskStatus status);

}
