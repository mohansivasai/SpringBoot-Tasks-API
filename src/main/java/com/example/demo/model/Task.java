package com.example.demo.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name="Tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer task_Id;
	
	
	@Column(nullable = false, unique = true, updatable = false, columnDefinition = "CHAR(36)")
	private String uuid;

	
    @Column(nullable = false)
	private String task_name;
	
	private String description;
	
	@Enumerated(EnumType.STRING) 
	private Status status;
	
	
	public enum Status{
		PENDING, IN_PROGRESS, COMPLETED;
	}
	
	@PrePersist
    public void ensureUuid() {
        if (uuid == null) {
            uuid = UUID.randomUUID().toString();
        }
    }

	public Object getTitle() {
		// TODO Auto-generated method stub
		return null;
	}

}
