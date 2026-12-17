package com.mmorenilladev.taskmanager.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mmorenilladev.taskmanager.exceptions.TaskNotFoundException;
import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskStatus;
import com.mmorenilladev.taskmanager.repositories.TaskRepository;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

/**
 * 
 * Implementation of the TaskWebService interface.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Service
public class TaskWebServiceImpl implements TaskWebService {

    private final TaskRepository taskRepository;

    /**
     * Constructor para inyección de dependencias
     * 
     * @param taskRepository
     */
    private TaskWebServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * 
     * {@inheritDoc}
     * Implementación del servicio
     */
    @Override
    public List<Task> findByStatus(TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatus(status);
        if (tasks.isEmpty()) {
            throw new TaskNotFoundException(TaskUtils.TASK_NOT_FOUND_MESSAGE);
        } else {
            return tasks;
        }
    }

}
