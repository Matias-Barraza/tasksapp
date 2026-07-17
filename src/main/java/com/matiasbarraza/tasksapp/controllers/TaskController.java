package com.matiasbarraza.tasksapp.controllers;

import com.matiasbarraza.tasksapp.domain.dto.TaskDto;
import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.mappers.TaskMapper;
import com.matiasbarraza.tasksapp.services.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://localhost:5173"})
@RequiredArgsConstructor
@RestController
@Tag(name = "Tasks", description = "Endpoints for managing tasks")
@RequestMapping("v1/task-lists/{taskListId}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @Operation(summary = "Get all tasks for a task list")
    @ApiResponse(responseCode = "200", description = "Returns all tasks for a task list")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ResponseEntity<List<TaskDto>> findAll(@PathVariable Long taskListId) {
        return ResponseEntity.ok(taskService
                .findAll(taskListId)
                .stream()
                .map(taskMapper::toDto)
                .toList()
        );
    }

    @Operation(summary = "Get a task by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task found"),
            @ApiResponse(responseCode = "404", description = "Task not found")})
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> findById (@PathVariable Long taskListId, @PathVariable Long id) {
        Task task = taskService.findById(taskListId, id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        return ResponseEntity.ok(taskMapper.toDto(task));
    }

    @Operation(summary = "Create a new task")
    @ApiResponse(responseCode = "201", description = "Task created successfully")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<TaskDto> create(@PathVariable Long taskListId,
                                          @Valid @RequestBody TaskDto taskDto) {
        Task createdTask = taskService.create(taskListId, taskMapper.fromDto(taskDto));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskMapper
                        .toDto(createdTask));
    }

    @Operation(summary = "Update a task")
    @ApiResponse(responseCode = "200", description = "Task updated successfully")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> update(@PathVariable Long taskListId,
                                          @PathVariable Long id,
                                          @Valid @RequestBody TaskDto taskDto) {
        Task updatedTask = taskService.update(
                taskListId,
                id,
                taskMapper.fromDto(taskDto)
        );
        return ResponseEntity.ok(taskMapper.toDto(updatedTask));
    }

    @Operation(summary = "Delete a task")
    @ApiResponse(responseCode = "204", description = "Task deleted successfully")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long taskListId, @PathVariable Long id) {
        taskService.delete(taskListId, id);
        return  ResponseEntity.noContent().build();
    }


}
