package com.Dee.LockIn.domain.entities.mappers;

import com.Dee.LockIn.domain.entities.Task;
import com.Dee.LockIn.domain.entities.dto.TaskDto;

public interface TaskMapper {
    Task fromDto(TaskDto taskDto);
    TaskDto  toDto(Task task);
}
