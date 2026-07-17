package com.matiasbarraza.tasksapp.domain.dto;

import com.matiasbarraza.tasksapp.domain.enums.TaskPriority;
import com.matiasbarraza.tasksapp.domain.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Schema(description = "Task data transfer object")
public record TaskDto(
        @Schema(description = "Task ID", example = "1")
        Long id,

        @NotBlank(message = "Title is required")
        @Size(max = 30, message = "The title is too long, consider it a description")
        @Schema(description = "Task title", example = "Finish backend API")
        String title,

        @Schema(description = "Task description", example = "Complete REST endpoints")
        String description,

        @Future(message = "It must be a future date")
        @Schema(description = "Due date", example = "2026-03-25T10:00:00")
        LocalDateTime dueDate,

        @Schema(description = "Task status", example = "OPEN")
        TaskStatus status,

        @Schema(description = "Task priority", example = "HIGH")
        TaskPriority priority
) {
}
