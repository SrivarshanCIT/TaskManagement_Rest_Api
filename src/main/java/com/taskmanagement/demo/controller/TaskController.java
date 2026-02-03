package com.taskmanagement.demo.controller;

import com.taskmanagement.demo.dto.TaskRequestDTO;
import com.taskmanagement.demo.dto.TaskResponseDTO;
import com.taskmanagement.demo.dto.TaskStatusUpdateDTO;
import com.taskmanagement.demo.service.TaskService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "Tasks API", description = "Tasks management operations")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;


    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<TaskResponseDTO> createTask(@PathVariable Long userId, @Valid @RequestBody TaskRequestDTO dto) {
        TaskResponseDTO responseDTO = taskService.createTask(userId, dto);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByUser( @PathVariable Long userId) {

        return ResponseEntity.ok(taskService.getTaskByUser(userId));
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TaskResponseDTO> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestBody TaskStatusUpdateDTO dto) {

        return ResponseEntity.ok(
                taskService.updateTask(taskId, dto.isCompleted())
        );
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }


}
