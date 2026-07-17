package com.matiasbarraza.tasksapp.mappers;

import com.matiasbarraza.tasksapp.domain.dto.TaskListDto;
import com.matiasbarraza.tasksapp.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);

}
