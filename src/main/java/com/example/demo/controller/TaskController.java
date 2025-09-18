package com.example.demo.controller;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.TaskDTO;
import com.example.demo.service.ITaskService;

@RestController
@RequestMapping("/v1/api/task")
public class TaskController {

	@Autowired
	private ITaskService taskservice;
	
	
	@PostMapping
	public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO dto) {
		return new  ResponseEntity<TaskDTO>(taskservice.createTask(dto),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<TaskDTO>> fetchAll(){
		return ResponseEntity.ok(taskservice.fetchAllTasks());
	}
	
	
	@GetMapping("/{uuid}")
	public ResponseEntity<TaskDTO> fetchByUuid(@PathVariable("uuid") String uuid){
		return ResponseEntity.ok(taskservice.fetchByUuid(uuid));
	}
	
	
	@DeleteMapping("/{uuid}")
	public ResponseEntity<Void> deleteTask(@PathVariable("uuid") String uuid){
		taskservice.deleteTask(uuid);
		return ResponseEntity.noContent().build();
	}
	
	
	@PutMapping("/{uuid}")
	public ResponseEntity<TaskDTO> updateTask(@PathVariable("uuid") String uuid, @RequestBody TaskDTO dto) {
		return new ResponseEntity<TaskDTO>(taskservice.updateTaskByUuid(uuid, dto),HttpStatus.CREATED);
	}
	
    @PatchMapping("/{uuid}")
    public ResponseEntity<TaskDTO> patchTask(@PathVariable("uuid") String uuid, @RequestBody TaskDTO dto) throws BadRequestException {
        TaskDTO updated = taskservice.patchTaskByUuid(uuid, dto);
        return ResponseEntity.ok(updated);
    }
	
	
}
