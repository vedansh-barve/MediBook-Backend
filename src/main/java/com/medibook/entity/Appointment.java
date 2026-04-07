package com.medibook.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "appointment")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Appointment {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer appointmentId;
	
	@Column(nullable = false)
	private int patientId;

	@Column(nullable = false)
	private int providerId;
	
	@Column(nullable = false)
	private int slotId;
	
	private String serviceType; // e.g General Consultation, Follow-Up
	
	@Column(nullable = false)
	private LocalDate appointmentDate;
	
	@Column(nullable = false)
	private LocalTime startTime;
	
	@Column(nullable = false)
	private LocalTime endTime;
	
	// Status: Scheduled, Completed, Cancelled, No-Show
	private String status;
	
	@Column(length = 1000)
	private String notes;
	
	// Mode: In-Person or Teleconsultation
	private String modeOfConsultation;
	
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	
	@PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
