package com.Dee.LockIn.services.impl;

import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.repositories.TaskListRepository;
import com.Dee.LockIn.services.TaskListService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
}
