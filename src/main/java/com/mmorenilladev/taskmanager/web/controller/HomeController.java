package com.mmorenilladev.taskmanager.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mmorenilladev.taskmanager.models.TaskStatus;
import com.mmorenilladev.taskmanager.web.service.TaskWebService;

import org.springframework.web.bind.annotation.GetMapping;

/**
 * 
 * Controlador para la gestión de tareas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Controller
@RequestMapping("/tasks")
public class HomeController {

    private final TaskWebService taskWebService;

    /**
     * Constructor con inyección de dependencias
     * 
     * @param taskWebService
     */
    public HomeController(TaskWebService taskWebService) {
        this.taskWebService = taskWebService;
    }

    /**
     * Devuelve la plantilla con todas las tareas
     * 
     * @param model
     * @return vista con todas las tareas
     */
    @GetMapping("")
    public String getTasks(Model model) {
        model.addAttribute("tasks_pending", taskWebService.findByStatus(TaskStatus.PENDING));
        model.addAttribute("tasks_in_progress", taskWebService.findByStatus(TaskStatus.IN_PROGRESS));
        model.addAttribute("tasks_done", taskWebService.findByStatus(TaskStatus.DONE));
        return "index";
    }

}
