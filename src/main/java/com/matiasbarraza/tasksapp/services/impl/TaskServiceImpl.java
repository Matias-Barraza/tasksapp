package com.matiasbarraza.tasksapp.services.impl;

import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.domain.enums.TaskPriority;
import com.matiasbarraza.tasksapp.domain.enums.TaskStatus;
import com.matiasbarraza.tasksapp.repositories.TaskListRepository;
import com.matiasbarraza.tasksapp.repositories.TaskRepository;
import com.matiasbarraza.tasksapp.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskListRepository taskListRepository;
    private final TaskRepository taskRepository;
    private final Clock clock;

    @Transactional(readOnly = true)
    @Override
    public List<Task> findAll(Long taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Task> findById(Long taskListId, Long id) {
        return taskRepository.findByTaskListIdAndId(taskListId, id);
    }

    @Transactional
    @Override
    public Task create(Long taskListId, Task task) {
        if (task.getId() != null) {
            throw new IllegalArgumentException("Task cannot have an ID");
        }
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task must have a title");
        }

        TaskList taskList =
                taskListRepository
                        .findById(taskListId)
                        .orElseThrow(() ->
                                new IllegalArgumentException("TaskList with id " + taskListId + " does not exist!"));

        TaskStatus taskStatus = TaskStatus.OPEN;
        TaskPriority taskPriority =
                Optional.ofNullable(task.getPriority())
                        .orElse(TaskPriority.MEDIUM);
        LocalDateTime now = LocalDateTime.now(clock);

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                now,
                now);

        return taskRepository.save(taskToSave);
    }

    @Transactional
    @Override
    public Task update(Long taskListId, Long taskId, Task task) {
        if (task.getId() == null) {
            throw new IllegalArgumentException("Task must have an ID");
        }
        if (!Objects.equals(task.getId(), taskId)) {
            throw new IllegalArgumentException("Task IDs do not match");
        }
        if (task.getStatus() == null) {
            throw new IllegalArgumentException("Task must have a valid status");
        }
        if (task.getPriority() == null) {
            throw new IllegalArgumentException("Task must have a valid priority");
        }

        Task existingTask = taskRepository
                .findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setStatus(task.getStatus());
        existingTask.setPriority(task.getPriority());
        existingTask.setUpdatedAt(LocalDateTime.now(clock));

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void delete(Long taskListId, Long id) {
        taskRepository.deleteByTaskListIdAndId(taskListId, id);
    }
}
