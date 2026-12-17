package com.Dee.LockIn.services.impl;

import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.repositories.TaskListRepository;
import com.Dee.LockIn.services.TaskListService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;

    public TaskListServiceImpl(TaskListRepository taskListRepsoitory) {
        this.taskListRepository = taskListRepsoitory;
    }

    @Override
    public List<TaskList> listTaskList() {
        return taskListRepository.findAll();
    }


    @Override
    public TaskList createTaskList(TaskList taskList) {
        if(null !=taskList.getId()){
            throw new IllegalArgumentException("Task list already has an ID");
        }
        if(null == taskList.getTitle() || taskList.getTitle().isBlank()){
            throw  new IllegalArgumentException("The list title must be filled");
        }
        LocalDateTime now = LocalDateTime.now();
          return taskListRepository.save(new TaskList(
                null,
                taskList.getTitle(),
                taskList.getDescription(),
                null,
                now,
                now

        ));
    }

    @Override
    public Optional<TaskList> getTaskList(UUID id) {
        return taskListRepository.findById(id);
    }

    @Transactional
    @Override
    public TaskList updateTaskList(UUID taskListId, TaskList taskList) {
        if(null == taskList.getId()){
            throw new IllegalArgumentException("Task List must get an Id");
        }
        if (!Objects.equals(taskList.getId(), taskListId)){
            throw new IllegalArgumentException("Attempting to change Task List id, This is not permitted");
        }

        TaskList existingTaskList = taskListRepository.findById(taskListId).orElseThrow
                (()-> new IllegalArgumentException("Task List not found"));

    existingTaskList.setTitle(taskList.getTitle());
    existingTaskList.setDescription(taskList.getDescription());
    existingTaskList.setUpdated(LocalDateTime.now());
    return taskListRepository.save(existingTaskList);
    }

    @Transactional
    @Override
    public void deleteTaskList(UUID taskListId) {
        taskListRepository.deleteById(taskListId);
    }


}
