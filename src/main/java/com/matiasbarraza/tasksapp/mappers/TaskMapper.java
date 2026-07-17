package com.matiasbarraza.tasksapp.mappers;

import com.matiasbarraza.tasksapp.domain.dto.TaskDto;
import com.matiasbarraza.tasksapp.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);

}