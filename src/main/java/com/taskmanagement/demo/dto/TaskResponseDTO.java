package com.taskmanagement.demo.dto;


import lombok.Data;

@Data
public class TaskResponseDTO {

    private Long Id ;
    private String title;
    private String description;
    private boolean completed;
}
