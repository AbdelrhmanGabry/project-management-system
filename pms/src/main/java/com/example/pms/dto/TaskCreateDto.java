package com.example.pms.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.pms.model.Priority;

import lombok.Data;

@Data
public class TaskCreateDto {

    private String title;
    private String description;
    private Priority priority;
    private LocalDateTime dueDate;
    private UUID assignedTo;
    
}
