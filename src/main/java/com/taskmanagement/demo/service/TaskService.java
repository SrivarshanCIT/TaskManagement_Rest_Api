package com.taskmanagement.demo.service;


import com.taskmanagement.demo.dto.TaskRequestDTO;
import com.taskmanagement.demo.dto.TaskResponseDTO;

import java.util.List;

public interface TaskService {
    TaskResponseDTO createTask(Long userId,TaskRequestDTO dto);
    TaskResponseDTO updateTask(Long taskId,boolean completed);
    List<TaskResponseDTO> getTaskByUser(Long userId);
    void deleteTask(Long taskId);

}
