
package com.Dee.LockIn.services.impl;

import com.Dee.LockIn.domain.entities.Task;
import com.Dee.LockIn.domain.entities.TaskList;
import com.Dee.LockIn.domain.entities.TaskPriority;
import com.Dee.LockIn.domain.entities.TaskStatus;
import com.Dee.LockIn.repositories.TaskListRepository;
import com.Dee.LockIn.repositories.TaskRepository;
import com.Dee.LockIn.services.TaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(
            TaskRepository taskRepository,
            TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {

        if (task.getId() != null) {
            throw new IllegalArgumentException("Task Already has an Id");
        }

        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task must get a title");
        }

        TaskPriority taskPriority = Optional
                .ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = Optional
                .ofNullable(task.getStatus())
                .orElse(TaskStatus.OPEN);

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid Task List ID provided"));

        LocalDateTime now = LocalDateTime.now();

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                now,
                now,
                taskList
        );

        return taskRepository.save(taskToSave);
    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);

    }

    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        if(null == task.getId()){
            throw  new IllegalArgumentException("Task must have an ID");
        }
        if(!Objects.equals(taskId, task.getId())){
             throw new IllegalArgumentException("Task ID's do not match");
        }
        if(null == task.getPriority()){
            throw new IllegalArgumentException("Task must have a valid priority");
        }
        if (null == task.getStatus()){
            throw new IllegalArgumentException("Task must have a valid Status");
        }
          Task existingTask =  taskRepository.findByTaskListIdAndId(taskListId,taskId)
                .orElseThrow(()-> new IllegalArgumentException("Task not found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdated(LocalDateTime.now());

      return taskRepository.save(existingTask);
    }
    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
    }

}
