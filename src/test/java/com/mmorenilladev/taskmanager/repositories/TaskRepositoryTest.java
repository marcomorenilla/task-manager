package com.mmorenilladev.taskmanager.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskStatus;

/**
 * Clase de prueba para la interfaz TaskRepository.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@DataJpaTest
@DisplayName("Tests de capa repositorio")
@Sql("/test-data.sql")
@ActiveProfiles("test")
public class TaskRepositoryTest {
    @Autowired
    private TaskRepository taskRepository;

    @Test
    @DisplayName("Test findAll")
    void findAll_shouldReturnTasks_whenTasksExist() {
        List<Task> tasks = taskRepository.findAll();
        assertEquals(3, tasks.size());
    }

    @Test
    @DisplayName("Test findById cuando existe")
    void findById_shouldReturnTask_whenTaskExists() {
        Task task = taskRepository.findById(1L).orElse(null);
        assertEquals("Tarea PENDING alta", task.getTitle());
    }

    @Test
    @DisplayName("Test findById cuando no existe")
    void findById_shouldReturnEmptyOptional_whenTaskDoesNotExist() {
        java.util.Optional<Task> task = taskRepository.findById(999L);
        assertEquals(java.util.Optional.empty(), task);
    }

    @Test
    @DisplayName("Test findByStatus")
    void findByStatus_shouldReturnTasks_whenTasksExist() {
        List<Task> tasks = taskRepository.findByStatus(TaskStatus.PENDING);
        assertEquals(1, tasks.size());
    }

    @Test
    @DisplayName("Test findByCategoryId")
    void findByCategoryId_shouldReturnTasks_whenTasksExist() {
        Page<Task> tasks = taskRepository.findByCategoryId(1L, PageRequest.of(0, 10));
        assertEquals(2, tasks.getNumberOfElements());
    }

    @Test
    @DisplayName("Test findByTagId")
    void findByTagId_shouldReturnTasks_whenTasksExist() {
        Page<Task> tasks = taskRepository.findByTagId(1L, PageRequest.of(0, 10));
        assertEquals(2, tasks.getNumberOfElements());
    }

    @Test
    @DisplayName("Test findByDueDateBefore")
    void findByDueDateBefore_shouldReturnTasks_whenTasksExist() {
        List<Task> tasks = taskRepository.findByDueDateBefore(LocalDate.of(LocalDate.now().getYear() + 1, 12, 31));
        assertEquals(3, tasks.size());
    }

    @Test
    @DisplayName("Test save")
    void save_shouldPersistNewTask_whenTaskIsSaved() {
        Task task = new Task();
        task.setTitle("Nueva Tarea");
        task.setDescription("Descripción de la nueva tarea");
        task.setStatus(TaskStatus.PENDING);
        task.setDueDate(LocalDate.now().plusDays(1));
        Task savedTask = taskRepository.save(task);
        assertNotNull(savedTask.getId());
    }

    @Test
    @DisplayName("Test deleteById")
    void deleteById_shouldRemoveTask_whenTaskIsDeleted() {
        taskRepository.deleteById(1L);
        assertFalse(taskRepository.findById(1L).isPresent());
    }
}
