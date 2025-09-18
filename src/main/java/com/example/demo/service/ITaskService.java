package com.example.demo.service;

import java.util.List;

import org.apache.coyote.BadRequestException;

import com.example.demo.dto.TaskDTO;

import jakarta.transaction.Transactional;

public interface ITaskService {
	public TaskDTO createTask(TaskDTO dto);

	public List<TaskDTO> fetchAllTasks();
	
	public TaskDTO fetchByUuid(String uuid);
	
	@Transactional
	public void deleteTask(String uuid);
		
	public TaskDTO updateTaskByUuid(String uuid, TaskDTO dto);
	
	 public TaskDTO patchTaskByUuid(String uuid, TaskDTO dto) throws BadRequestException;
}
