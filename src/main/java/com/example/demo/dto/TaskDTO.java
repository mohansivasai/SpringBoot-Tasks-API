package com.example.demo.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

	
	    private String uuid;  // public key
		
		private String task_name;
		
		private String description;
		
		private String status; // PENDING, IN_PROGRESS, COMPLETED;
		
}
