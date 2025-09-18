package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Task;

public interface ITaskRepository extends JpaRepository<Task, Long> {

	boolean existsByUuid(String uuid);
	
	void deleteByUuid(String uuid);
	
	Optional<Task> findByUuid(String uuid);
	
}
