package com.Dee.LockIn.domain.entities.dto;

import com.Dee.LockIn.domain.entities.TaskPriority;
import com.Dee.LockIn.domain.entities.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueTime,
        TaskStatus status,
        TaskPriority priority
) {

}
