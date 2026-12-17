package com.mmorenilladev.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 
 * Clase principal de la aplicación Taskmanager.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@SpringBootApplication
public class TaskmanagerApplication {

	/**
	 * Método principal de la aplicación.
	 * 
	 * @param args Argumentos de la línea de comandos.
	 */
	public static void main(String[] args) {
		SpringApplication.run(TaskmanagerApplication.class, args);
	}

}
