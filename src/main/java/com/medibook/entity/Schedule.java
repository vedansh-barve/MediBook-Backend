package com.medibook.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "schedule")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer slotId;
	
	@Column(nullable = false)
	private int providerId;
	
	@Column(nullable = false)
	private LocalDate date;
	
	@Column(nullable = false)
	private LocalDateTime startTime;
	
	@Column(nullable = false)
	private LocalDateTime endTime;
	
	@Column(nullable = false)
	private int durationMinutes;
	
	@Column(nullable = false)
	private Boolean isBooked;
	
	@Column(nullable = false)
	private Boolean isBlocked;
	
	private String recurrence;
	
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;
	
	// Auto set createdAt
    @PrePersist
    public void prePersist() {
    	this.createdAt = LocalDateTime.now();
        // Ensure defaults are set if null
        if (this.isBooked == null) this.isBooked = false;
        if (this.isBlocked == null) this.isBlocked = false;
    }
}
