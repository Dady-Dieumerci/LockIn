package com.Dee.LockIn.domain.entities.mappers.impl;

import com.Dee.LockIn.domain.entities.Task;
import com.Dee.LockIn.domain.entities.dto.TaskDto;
import com.Dee.LockIn.domain.entities.mappers.TaskMapper;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {
    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueTime(),
                taskDto.status(),
                taskDto.priority(),
                null,
                null,
                null
        );
    }

    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getDueDate(),
                        task.getStatus(),
                        task.getPriority()
                );
    }
}
