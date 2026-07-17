package com.matiasbarraza.tasksapp.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Schema(description = "Task list data transfer object")
public record TaskListDto(
        @Schema(description = "List ID", example = "1")
        Long id,

        @NotBlank(message = "Title is required")
        @Size(max = 30, message = "The title is too long, consider it a description")
        @Schema(description = "Title of the task list", example = "Work Project")
        String title,

        @Schema(description = "Description of the task list", example = "Tasks for backend module")
        String description,

        @Schema(description = "Total number of tasks in the list", example = "5")
        Integer count,

        @Schema(description = "Progress of the task list in percentage", example = "60.5")
        Double progress,

        @Schema(description = "Collection of tasks associated with this list")
        List<TaskDto> tasks
) {
}
