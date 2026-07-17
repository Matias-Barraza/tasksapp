package com.matiasbarraza.tasksapp.services;

import com.matiasbarraza.tasksapp.domain.entities.TaskList;

import java.util.List;
import java.util.Optional;

public interface TaskListService {

    List<TaskList> findAll();

    Optional<TaskList> findById(Long id);

    TaskList create(TaskList taskList);

    TaskList update(Long id, TaskList taskList);

    void delete(Long id);

}