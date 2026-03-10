package com.example.TaskMangementProject.repository;

import com.example.TaskMangementProject.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findAllByUsersId(Long userId);
}
