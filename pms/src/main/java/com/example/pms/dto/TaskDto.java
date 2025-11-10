package com.example.pms.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.example.pms.model.Priority;

import lombok.Data;

@Data
public class TaskDto {

    private UUID id;
    private String title;
    private String description;
    private Priority priority;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID assignedTo;

}
