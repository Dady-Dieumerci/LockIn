package com.Dee.LockIn.services.impl;

import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.repositories.TaskListRepository;
import com.Dee.LockIn.services.TaskListService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepsoitory;

    public TaskListServiceImpl(TaskListRepository taskListRepsoitory) {
        this.taskListRepsoitory = taskListRepsoitory;
    }

    @Override
    public List<TaskList> listTaskList() {
        return taskListRepsoitory.findAll();
    }

    @Override
    public TaskList createTaskList(TaskList taskList) {
        return null;
    }
}
