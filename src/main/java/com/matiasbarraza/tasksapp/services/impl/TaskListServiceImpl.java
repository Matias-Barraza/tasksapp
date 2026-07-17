package com.matiasbarraza.tasksapp.services.impl;

import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.repositories.TaskListRepository;
import com.matiasbarraza.tasksapp.services.TaskListService;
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
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;
    private final Clock clock;

    @Transactional(readOnly = true)
    @Override
    public List<TaskList> findAll() {
        return taskListRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<TaskList> findById(Long id) {
        return taskListRepository.findById(id);
    }

    @Transactional
    @Override
    public TaskList create(TaskList taskList) {
        if (taskList.getId() != null) {
            throw new IllegalArgumentException("New Task List cannot have an ID");
        }
        LocalDateTime now = LocalDateTime.now(clock);
        return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now
        ));
    }

    @Transactional
    @Override
    public TaskList update(Long id, TaskList taskList) {
        if (taskList.getId() == null) {
            throw new IllegalArgumentException("Task List must have an ID");
        }
        if(!Objects.equals(taskList.getId(),id)) {
            throw new IllegalArgumentException("Attempting to change task list ID, this is not permitted");
        }

        TaskList existingTaskList = taskListRepository
                .findById(taskList.getId())
                .orElseThrow(() -> new IllegalArgumentException("Task List not found"));

        existingTaskList.setTitle(taskList.getTitle());
        existingTaskList.setDescription(taskList.getDescription());
        existingTaskList.setUpdatedAt(LocalDateTime.now(clock));

        return taskListRepository.save(existingTaskList);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        taskListRepository.deleteById(id);
    }
}
