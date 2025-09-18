package com.example.demo.requestmapping;

import org.springframework.stereotype.Component;

import com.example.demo.dto.TaskDTO;
import com.example.demo.model.Task;

import lombok.Data;

@Component
@Data
public class TasktoDTOConverter {

    public TaskDTO toDto(Task task) {
        TaskDTO dto = new TaskDTO();
        dto.setUuid(task.getUuid());
        dto.setTask_name(task.getTask_name());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus().name());
        return dto;
    }

    public Task toEntity(TaskDTO dto) {
        Task task = new Task();
        task.setTask_name(dto.getTask_name());
        task.setDescription(dto.getDescription());
        if (dto.getStatus() != null) {
            task.setStatus(Task.Status.valueOf(dto.getStatus()));
        }
        return task;
    }
}