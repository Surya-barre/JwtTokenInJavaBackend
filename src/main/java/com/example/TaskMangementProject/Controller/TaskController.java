package com.example.TaskMangementProject.Controller;

import com.example.TaskMangementProject.payload.TaskDto;
import com.example.TaskMangementProject.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/task")
public class TaskController {
    @Autowired
    TaskService taskService;
@PostMapping("/{userId}/tasks")
    public ResponseEntity<TaskDto> saveTask(@PathVariable   Long userId, @RequestBody TaskDto taskDto)
    {
        return new ResponseEntity<>(taskService.saveTask(userId, taskDto),HttpStatus.CREATED);
    }
    @GetMapping("/{userId}/tasks")
    public ResponseEntity<List<TaskDto>> getAllTasks(@PathVariable long userId){
        return new ResponseEntity<>(taskService.getAllTasks(userId),HttpStatus.OK);
    }

    @GetMapping("/{userId}/tasks/{taskId}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable Long userId, @PathVariable Long taskId) {
        return new ResponseEntity<>(taskService.getTaskById(userId, taskId), HttpStatus.OK);
    }
 @PreAuthorize(value="hasRole('ROLE_ADMIN') or @taskService.isTaskOwner(#userId, #taskId)")
    @DeleteMapping("/{userId}/tasks/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable Long userId, @PathVariable Long taskId) {
        taskService.deleteTaskById(userId, taskId);
       return new ResponseEntity<>("Task deleted successfully", HttpStatus.OK);
     }

}
