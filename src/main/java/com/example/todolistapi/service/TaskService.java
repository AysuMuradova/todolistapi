package com.example.todolistapi.service;

import com.example.todolistapi.model.AppToDoList;
import com.example.todolistapi.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
 private  final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<AppToDoList> getAllTasks(){
        return taskRepository.findAll();
    }

    public AppToDoList getTaskById(Integer id){
        return taskRepository.findById(id).get();
    }

    public AppToDoList createTask(AppToDoList appToDoList){
        return taskRepository.save(appToDoList);
    }
    public AppToDoList updateTask(AppToDoList appToDoList,Integer id){
        AppToDoList taskByIdId = getTaskById(id);
        taskByIdId.setTitle(appToDoList.getTitle());
        taskByIdId.setDescription(appToDoList.getDescription());
        return taskRepository.save(taskByIdId);

    }
    public void deleteTask(Integer id){
        taskRepository.deleteById(id);
    }




}
