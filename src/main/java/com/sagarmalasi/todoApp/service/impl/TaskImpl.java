package com.sagarmalasi.todoApp.service.impl;

import com.sagarmalasi.todoApp.DTO.CreateTaskRequest;
import com.sagarmalasi.todoApp.DTO.EditTaskRequest;
import com.sagarmalasi.todoApp.DTO.TaskDto;
import com.sagarmalasi.todoApp.entity.Status;
import com.sagarmalasi.todoApp.entity.Task;
import com.sagarmalasi.todoApp.repository.TaskRepository;
import com.sagarmalasi.todoApp.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TaskImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll().stream().map(task -> modelMapper.map(task,TaskDto.class)).toList();
    }

    @Override
    public TaskDto addNewTask(CreateTaskRequest createTaskRequest) {
        Task task = modelMapper.map(createTaskRequest,Task.class);
        Task newTask = taskRepository.save(task);
        return modelMapper.map(newTask,TaskDto.class);

    }

    @Override
    public TaskDto markAsCompleted(Long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(Status.COMPLETED);
        taskRepository.save(task);
        return modelMapper.map(task,TaskDto.class);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);

    }

    @Override
    public TaskDto updateTask(Long id, EditTaskRequest editTaskRequest) {
        Task task = taskRepository.findById(id).orElseThrow();
        modelMapper.map(editTaskRequest,task);
        task = taskRepository.save(task);
        return modelMapper.map(task,TaskDto.class);

    }
}
