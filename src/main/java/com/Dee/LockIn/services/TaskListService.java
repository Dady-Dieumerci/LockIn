package com.Dee.LockIn.services;

import com.Dee.LockIn.domain.entities.TaskList;

import java.util.List;

public interface TaskListService {
    List<TaskList>listTaskList();
    TaskList createTaskList(TaskList taskList);
}
