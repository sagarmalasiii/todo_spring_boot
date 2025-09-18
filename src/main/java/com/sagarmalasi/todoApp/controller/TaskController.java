package com.sagarmalasi.todoApp.controller;

import com.sagarmalasi.todoApp.DTO.CreateTaskRequest;
import com.sagarmalasi.todoApp.DTO.EditTaskRequest;
import com.sagarmalasi.todoApp.DTO.TaskDto;
import com.sagarmalasi.todoApp.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskDto>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());

    }

    @PostMapping
    public ResponseEntity<TaskDto> addNewTask(@RequestBody CreateTaskRequest createTaskRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addNewTask(createTaskRequest));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskDto> markAsCompleted(@PathVariable Long id){
        return ResponseEntity.ok(taskService.markAsCompleted(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable Long id, @RequestBody EditTaskRequest editTaskRequest){
        return ResponseEntity.ok(taskService.updateTask(id,editTaskRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }


}
