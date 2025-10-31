package com.devstev.tasks.mappers;

import com.devstev.tasks.domain.dto.TaskListDto;
import com.devstev.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
