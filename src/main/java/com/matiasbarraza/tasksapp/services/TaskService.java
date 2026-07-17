package com.matiasbarraza.tasksapp.services;

import com.matiasbarraza.tasksapp.domain.entities.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    List<Task> findAll(Long taskListId);

    Optional<Task> findById(Long taskListId, Long taskId);

    Task create(Long taskListId, Task task);

    Task update(Long taskListId, Long taskId, Task task);

    void delete(Long taskListId, Long taskId);

}