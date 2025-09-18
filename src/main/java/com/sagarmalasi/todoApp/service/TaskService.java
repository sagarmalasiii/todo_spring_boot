package com.sagarmalasi.todoApp.service;

import com.sagarmalasi.todoApp.DTO.CreateTaskRequest;
import com.sagarmalasi.todoApp.DTO.EditTaskRequest;
import com.sagarmalasi.todoApp.DTO.TaskDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface TaskService {
    List<TaskDto> getAllTasks();

    TaskDto addNewTask(CreateTaskRequest createTaskRequest);

    TaskDto markAsCompleted(Long id);

    void deleteTask(Long id);

    TaskDto updateTask(Long id, EditTaskRequest editTaskRequest);
}
