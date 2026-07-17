package com.matiasbarraza.tasksapp.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Tasks API",
                description = "REST API for managing task lists and tasks",
                version = "1.0.0",
                contact = @Contact(
                        name = "Matias Barraza",
                        email = "matiasbarraza292@gmail.com",
                        url = "https://www.linkedin.com/in/matias--barraza/"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080/api", description = "Local server")
        }
)

public class SwaggerConfig {
}
