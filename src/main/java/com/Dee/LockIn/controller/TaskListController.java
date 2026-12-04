package com.Dee.LockIn.controller;

import com.Dee.LockIn.domain.entities.dto.TaskListDto;
import com.Dee.LockIn.domain.entities.mappers.TaskListMapper;
import com.Dee.LockIn.services.TaskListService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/task-lists")
public class TaskListController {

    private final TaskListService taskListService;
    private final TaskListMapper taskListMapper;

    public TaskListController(TaskListService taskListService, TaskListMapper taskListMapper) {
        this.taskListService = taskListService;
        this.taskListMapper = taskListMapper;
    }

    @GetMapping
    public List<TaskListDto>listTaskLists(){
     return taskListService.listTaskList()
             .stream()
             .map(taskListMapper::toDto)
             .toList();
    }
}
