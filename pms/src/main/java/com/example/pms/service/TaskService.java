package com.example.pms.service;

import java.util.List;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import com.example.pms.dto.TaskCreateDto;
import com.example.pms.dto.TaskDto;
import com.example.pms.model.Task;
import com.example.pms.model.User;
import com.example.pms.repository.TaskRepository;
import com.example.pms.repository.UserRepository;



@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // Convert Entity → DTO
    private TaskDto toDto(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setPriority(task.getPriority());
        dto.setDescription(task.getDescription());
        dto.setAssignedTo(task.getAssignedTo().getId());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }

    // Convert DTO → Entity
    private Task toEntity(TaskCreateDto dto, User user) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setAssignedTo(user);
        return task;
    }

    public TaskDto createTask(TaskCreateDto dto) {

        User assignedUser = userRepository.findById(dto.getAssignedTo())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = toEntity(dto, assignedUser);

        Task saved = taskRepository.save(task);

        return toDto(saved);
    }

    
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
            .stream()
            .map(this::toDto)
            .toList();
    }


    
}
