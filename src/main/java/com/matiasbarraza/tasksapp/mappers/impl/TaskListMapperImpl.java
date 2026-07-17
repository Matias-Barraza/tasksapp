package com.matiasbarraza.tasksapp.mappers.impl;

import com.matiasbarraza.tasksapp.domain.dto.TaskListDto;
import com.matiasbarraza.tasksapp.domain.entities.Task;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;
import com.matiasbarraza.tasksapp.domain.enums.TaskStatus;
import com.matiasbarraza.tasksapp.mappers.TaskListMapper;
import com.matiasbarraza.tasksapp.mappers.TaskMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::fromDto)
                                .toList())
                        .orElse(null),
                null,
                null
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),
                calculateTaskListProgress(taskList.getTasks()),
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::toDto)
                                .toList())
                        .orElse(null)
        );
    }

    private double calculateTaskListProgress(List<Task> tasks) {
        if (null == tasks || tasks.isEmpty()) return 0.0;

        long completedTaskCount = tasks
                .stream()
                .filter(task -> TaskStatus.COMPLETED.equals(task.getStatus()))
                .count();

        return Math.round(((double) completedTaskCount / tasks.size()) * 100);
    }

}

