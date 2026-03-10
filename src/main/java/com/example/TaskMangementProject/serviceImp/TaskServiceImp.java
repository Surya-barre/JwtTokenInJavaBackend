package com.example.TaskMangementProject.serviceImp;

import com.example.TaskMangementProject.entity.Task;
import com.example.TaskMangementProject.entity.Users;
import com.example.TaskMangementProject.exception.TaskNotFound;
import com.example.TaskMangementProject.exception.UserNotFound;
import com.example.TaskMangementProject.payload.TaskDto;
import com.example.TaskMangementProject.repository.TaskRepository;
import com.example.TaskMangementProject.repository.UserRepository;
import com.example.TaskMangementProject.service.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImp implements TaskService {
    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;



    @Override
    public TaskDto saveTask(Long userId, TaskDto taskDto) {
        Users user= userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Task task = modelMapper.map(taskDto, Task.class);
        task.setUsers(user);

        Task savedTask = taskRepository.save(task);

        return modelMapper.map(savedTask, TaskDto.class);
    }

    @Override
    public List<TaskDto> getAllTasks(long userId) {
        Users user= userRepository.findById(userId).orElseThrow(() -> new UserNotFound("User not found"));
      List<Task> tasks = taskRepository.findAllByUsersId(userId);
        return tasks.stream().map(task -> modelMapper.map(task, TaskDto.class)).toList();
    }

    @Override
    public TaskDto getTaskById(Long userId, Long todoId) {
        Users user= userRepository.findById(userId).orElseThrow(() -> new UserNotFound("User not found"));
        Task task = taskRepository.findById(todoId).orElseThrow(() -> new TaskNotFound("Task not found"));

        if(user.getId() != task.getUsers().getId()) {
            throw new RuntimeException("Task does not belong to the user");
        }

        return modelMapper.map(task, TaskDto.class);
    }

    @Override
    public void deleteTaskById(Long userId, Long taskId) {
        Users user= userRepository.findById(userId).orElseThrow(() -> new UserNotFound("User not found"));
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new TaskNotFound("Task not found"));

        if(user.getId() != task.getUsers().getId()) {
            throw new RuntimeException("Task does not belong to the user");
        }

        taskRepository.deleteById(taskId);
    }
}
