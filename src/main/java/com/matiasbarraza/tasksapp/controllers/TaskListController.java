package com.matiasbarraza.tasksapp.controllers;

import com.matiasbarraza.tasksapp.domain.dto.TaskListDto;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.mappers.TaskListMapper;
import com.matiasbarraza.tasksapp.services.TaskListService;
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
@Tag(name = "Task Lists", description = "Endpoints for managing task lists")
@RequestMapping("v1/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    @Operation(summary = "Get all task lists")
    @ApiResponse(responseCode = "200", description = "Returns a list of all task with their progress")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public ResponseEntity<List<TaskListDto>> findAll() {
        return ResponseEntity.ok(taskListService
                .findAll()
                .stream()
                .map(taskListMapper::toDto)
                .toList()
        );
    }

    @Operation(summary = "Get a task list by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task list found"),
            @ApiResponse(responseCode = "404", description = "Task list not found")})
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public ResponseEntity<TaskListDto> findById(@PathVariable Long id) {
        TaskList taskList = taskListService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("TaskList not found"));

        return ResponseEntity.ok(taskListMapper.toDto(taskList));
    }

    @Operation(summary = "Create a new task list")
    @ApiResponse(responseCode = "201", description = "Task list created successfully")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<TaskListDto> create(@Valid @RequestBody TaskListDto taskListDto) {
        TaskList createdTaskList = taskListService.create(taskListMapper.fromDto(taskListDto));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskListMapper
                        .toDto(createdTaskList));
    }

    @Operation(summary = "Update an existing task list")
    @ApiResponse(responseCode = "200", description = "Task list updated successfully")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public ResponseEntity<TaskListDto> update(@PathVariable Long id,
                                              @Valid @RequestBody TaskListDto taskListDto) {
        TaskList updatedTaskList =
                taskListService.update(id, taskListMapper.fromDto(taskListDto));
        return ResponseEntity.ok(taskListMapper
                .toDto(updatedTaskList));
    }

    @Operation(summary = "Delete a task list and all its tasks")
    @ApiResponse(responseCode = "204", description = "Task list and all tasks deleted successfully")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskListService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
