package com.mmorenilladev.taskmanager.integration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.mmorenilladev.taskmanager.dtos.request.LoginRequestDTO;
import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;


/**
 * 
 * DataProvider Test de integración
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class DataProvider {


    public static TaskRequestDTO getTaskRequest() {
        return TaskRequestDTO.builder()
                .title("Test Task")
                .description("This is a test task")
                .status(TaskStatus.PENDING)
                .priority(TaskPriority.LOW)
                .build();
    }

    public static Task getTask() {
        Task task = new Task();
        task.setTitle("Task test");
        task.setDescription("This is a test task");
        task.setStatus(TaskStatus.PENDING);
        task.setPriority(TaskPriority.HIGH);
        return task;
    }

    public static LoginRequestDTO getLoginRequest(String username, String password) {
        return LoginRequestDTO.builder()
                .username(username)
                .password(password)
                .build();
    }

}
