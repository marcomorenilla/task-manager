package com.mmorenilladev.taskmanager.services;

import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;

import com.mmorenilladev.taskmanager.models.Category;
import com.mmorenilladev.taskmanager.models.Tag;
import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;


/**
 * Clase que proporciona datos para las pruebas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class DataProvider {

    /**
     * Constructor de la clase DataProvider.
     */
    private DataProvider() {
    }

    /**
     * Método que devuelve un Page con datos mockeados.
     *
     * @return Page con datos mockeados.
     */
    public static Page<Task> pagedMock() {
        Task task1 = taskMock();

        Pageable pageable = PageRequest.of(0, 10);

        return new PageImpl<>(
                List.of(task1),
                pageable,
                1);
    }

    /**
     * Método que devuelve un Task con datos mockeados.
     *
     * @return Task con datos mockeados.
     */
    public static Task taskMock() {
        return new Task(
                1L,
                "Tarea 1",
                "Descripción 1",
                TaskStatus.PENDING,
                TaskPriority.HIGH,
                LocalDate.of(2026, 12, 31),
                LocalDateTime.of(2026, 1, 1, 10, 0),
                new Category(1L, "category", "Descripción de la categoría", null),
                new ArrayList<Tag>(List.of(new Tag(1L, "bug", null))));
    }


    public static TaskRequestDTO newTaskMock() {
        return TaskRequestDTO.builder()
                .title("Tarea creada")
                .description("Descripción 1")
                .categoryId(1L)
                .tagIds(List.of(1L))
                .build();
    }


    public static Category categoryMock() {
        return new Category(1L, "category", "Descripción de la categoría", null);
    }


    public static Tag tagMock() {
        return new Tag(1L, "bug", null);
    }
}