package com.Dee.LockIn.domain.entities.mappers;

import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.domain.entities.dto.TaskListDto;

public interface TaskListMapper {

   TaskList fromDto(TaskListDto taskListDto);
   TaskListDto toDto(TaskList taskList);
}
