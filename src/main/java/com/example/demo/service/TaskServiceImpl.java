package com.example.demo.service;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TaskDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Task;
import com.example.demo.repository.ITaskRepository;
import com.example.demo.requestmapping.TasktoDTOConverter;

import jakarta.transaction.Transactional;

@Service
public class TaskServiceImpl implements ITaskService {
	
	@Autowired
	private ITaskRepository taskrepo;
	
	@Autowired
	private TasktoDTOConverter mapper;

	@Override
	public TaskDTO createTask(TaskDTO dto) {
		Task task = mapper.toEntity(dto);
		return mapper.toDto(taskrepo.save(task));
	}

	@Override
	public List<TaskDTO> fetchAllTasks() {
	    return taskrepo.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
	}

	@Override
	@Transactional
	public void deleteTask(String uuid) {
		if(!taskrepo.existsByUuid(uuid)) {
			throw new ResourceNotFoundException("Task not found with uuid"+uuid);
		}
		taskrepo.deleteByUuid(uuid);
	}

	@Override
	public TaskDTO fetchByUuid(String uuid) {
		if(!taskrepo.existsByUuid(uuid))
			throw new ResourceNotFoundException("Task not found with UUID:"+ uuid);
		return mapper.toDto(taskrepo.findByUuid(uuid).get());
	}

	@Override
	public TaskDTO updateTaskByUuid(String uuid, TaskDTO dto) {
		Task existing_task = taskrepo.findByUuid(uuid).orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID:"+uuid));
	    existing_task.setDescription(dto.getDescription());
	    existing_task.setTask_name(dto.getTask_name());

	    if (dto.getStatus() != null) {
	        existing_task.setStatus(Task.Status.valueOf(dto.getStatus().toUpperCase()));
	    }

	    return mapper.toDto(taskrepo.save(existing_task));
		
	}
	
	@Override
	@Transactional
    public TaskDTO patchTaskByUuid(String uuid, TaskDTO dto) throws BadRequestException {
        Task existing = taskrepo.findByUuid(uuid)
            .orElseThrow(() -> new ResourceNotFoundException("Task not found with UUID: " + uuid));

        // Only update fields that are present (non-null) in DTO
        if (dto.getTask_name() != null) {
            existing.setTask_name(dto.getTask_name());
        }
        if (dto.getDescription() != null) {
            existing.setDescription(dto.getDescription());
        }
        if (dto.getStatus() != null) {
            try {
                existing.setStatus(Task.Status.valueOf(dto.getStatus().toUpperCase()));
            } catch (IllegalArgumentException ex) {
                throw new BadRequestException("Invalid status value: " + dto.getStatus());
            }
        }

        Task saved = taskrepo.save(existing);
        return mapper.toDto(saved);
    }

	
}
