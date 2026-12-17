package com.mmorenilladev.taskmanager.controllers;

import java.util.List;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;

/**
 * Clase de datos para test TaskController Test
 * DataProvider
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class DataProvider {

    private DataProvider() {
    }

    public static PagedResponseDTO<TaskResponseDTO> pageResponseMock() {

        List<TaskResponseDTO> tasks = List.of(
                TaskResponseDTO.builder().id(1L).title("Task 1").description("Description 1").build(),
                TaskResponseDTO.builder().id(2L).title("Task 2").description("Description 2").build(),
                TaskResponseDTO.builder().id(3L).title("Task 3").description("Description 3").build());

        return PagedResponseDTO.<TaskResponseDTO>builder()
                .content(tasks)
                .pageNumber(1)
                .pageSize(10)
                .totalPages(0)
                .last(true)
                .build();
    }

    public static TaskResponseDTO taskMock() {
        return TaskResponseDTO.builder()
                .id(1L)
                .title("Task 1")
                .description("Description 1")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.DONE)
                .build();
    }

    public static TaskRequestDTO newTaskMock() {
        return TaskRequestDTO.builder()
                .title("Task 1")
                .description("Description 1")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.DONE)
                .build();
    }

    public static TaskRequestDTO newTaskMockWithEmptyTitle() {
        return TaskRequestDTO.builder()
                .title("")
                .description("Description 1")
                .priority(TaskPriority.MEDIUM)
                .status(TaskStatus.DONE)
                .build();
    }

    public static TaskRequestDTO newTaskMockWithInvalidStatus() {
        return TaskRequestDTO.builder()
                .title("Task 1")
                .description("Description 1")
                .priority(TaskPriority.MEDIUM)
                .build();
    }
}
