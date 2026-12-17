package com.Dee.LockIn.controller;

import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.domain.entities.dto.TaskListDto;
import com.Dee.LockIn.domain.entities.mappers.TaskListMapper;
import com.Dee.LockIn.services.TaskListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
    @PostMapping
    public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto){
        TaskList createdTaskList = taskListService.createTaskList(
                taskListMapper.fromDto(taskListDto)
        );
        return  taskListMapper.toDto(createdTaskList);
    }

    @GetMapping(path = "/{task_list_id}")
    public Optional<TaskListDto> getTaskList(
            @PathVariable("task_list_id") UUID taskListId
    ) {
        return taskListService.getTaskList(taskListId)
                .map(taskListMapper::toDto);
    }

    @PutMapping(path = "/{task_list_id}")
    public TaskListDto updateTaskList(
         @PathVariable("task_list_id") UUID taskListId,
         @RequestBody TaskListDto taskListDto
    ){
        TaskList updatedTaskList = taskListService.updateTaskList(
                 taskListId,
                 taskListMapper.fromDto(taskListDto)
         );
        return taskListMapper.toDto(updatedTaskList);

    }
    @DeleteMapping(path = "/{task_list_id}")
    void deleteTaskList(@PathVariable("task_list_id") UUID taskListId){
     taskListService.deleteTaskList(taskListId);
    }

}
