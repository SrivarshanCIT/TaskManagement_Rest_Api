package com.taskmanagement.demo.service.impl;

import com.taskmanagement.demo.dto.TaskRequestDTO;
import com.taskmanagement.demo.dto.TaskResponseDTO;
import com.taskmanagement.demo.entity.Task;
import com.taskmanagement.demo.entity.User;
import com.taskmanagement.demo.exception.ResourceNotFoundException;
import com.taskmanagement.demo.repository.TaskRepository;
import com.taskmanagement.demo.repository.UserRepository;
import com.taskmanagement.demo.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskResponseDTO createTask(Long userId, TaskRequestDTO dto) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setCompleted(false);
        task.setUser(user);
        user.getTasks().add(task);
        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);


    }

    @Override
    public TaskResponseDTO updateTask(Long taskId, boolean completed) {
        Task task = taskRepository.findById(taskId).orElseThrow(()-> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setCompleted(completed);
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }

    @Override
    public List<TaskResponseDTO> getTaskByUser(Long userId) {
         return taskRepository.findByUserId(userId)
                 .stream().map(this::mapToResponse).toList();

    }

    @Override
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);

    }

    private TaskResponseDTO mapToResponse(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.isCompleted());

        return dto;
    }
}
