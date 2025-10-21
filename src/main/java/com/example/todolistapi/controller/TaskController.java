package com.example.todolistapi.controller;

import com.example.todolistapi.model.AppToDoList;
import com.example.todolistapi.repository.TaskRepository;
import com.example.todolistapi.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/AppToDoList")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping("/allTasks")

    public List<AppToDoList> getAllTasks(){
       return taskService.getAllTasks();
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<AppToDoList> getTask(@PathVariable  Integer id){
        AppToDoList task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PostMapping("/createTask")
    public ResponseEntity<AppToDoList> createTask(@RequestBody AppToDoList task){
        taskService.createTask(task);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/updateTask/{id}")
    public ResponseEntity<AppToDoList> updateTask(@RequestBody AppToDoList task,@PathVariable  Integer id){
        AppToDoList updatedTask = taskService.updateTask(task, id);
        return ResponseEntity.ok(updatedTask);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<AppToDoList> deleteTask(@PathVariable  Integer id){
        taskService.deleteTask(id);
        return ResponseEntity.ok().build();
    }

}
