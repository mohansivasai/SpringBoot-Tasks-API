package com.example.demo.error;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

	private String status;
	
	private String message;
	
	private LocalDate localdate;
	
}
