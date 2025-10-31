package com.devstev.tasks.mappers;

import com.devstev.tasks.domain.dto.TaskDto;
import com.devstev.tasks.domain.entities.Task;

public interface TaskMapper {

   Task fromDto(TaskDto taskDto);

   TaskDto toDto(Task task);

}
