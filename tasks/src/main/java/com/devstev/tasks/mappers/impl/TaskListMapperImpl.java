package com.devstev.tasks.mappers.impl;

import com.devstev.tasks.domain.dto.TaskListDto;
import com.devstev.tasks.domain.entities.TaskList;
import com.devstev.tasks.mappers.TaskListMapper;
import com.devstev.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream().map(taskMapper::fromDto))
        );
    }

    @Override
    public TaskListDto toDto(TaskList taskList) {
        return null;
    }
}
