package com.mmorenilladev.taskmanager.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration

//@formatter:off
@OpenAPIDefinition(
        info = @Info(
                title = "API de Gestión de tareas",
                description = "Gestión de tareas con SpringBoot con JPA, lombok, thymeleaf, jpa, mysql, "
                        + "validaciones, test y seguridad",
                version = "1.0.0",
                contact = @Contact(
                        name = "Marco Antonio Morenilla",
                        email = "mmorenilla.dev@gmail.com",
                        url = "https://dev.mmorenilla.com"
                )
        ),
        servers = @Server(url = "http://localhost:8080")
)
//@formatter:on

public class OpenApiConfig {

}
