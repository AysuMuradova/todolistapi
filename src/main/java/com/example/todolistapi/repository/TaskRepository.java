package com.example.todolistapi.repository;

import com.example.todolistapi.model.AppToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<AppToDoList,Integer> {
}
