package com.example.TaskMangementProject.service;

import com.example.TaskMangementProject.payload.TaskDto;

import java.util.List;

public interface TaskService {
    public TaskDto saveTask(Long userId, TaskDto taskDto);
  public List<TaskDto> getAllTasks(long userId);
  public TaskDto getTaskById(Long userId,Long todoId);
  public void  deleteTaskById(Long userId,Long taskId);
}
