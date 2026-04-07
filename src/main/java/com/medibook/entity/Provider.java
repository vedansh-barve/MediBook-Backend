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
@Table(name = "providers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Provider {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer providerId;
	
	@Column(nullable = false, unique = true)
	private int userId;
	
	@Column(nullable = false)
	private String specialization; // E.g Cardiology, Pediatrics
	
	@Column(nullable = false)
	private String qualification;
	
	@Column(nullable = false)
	private int experienceYears;
	
	@Column(columnDefinition = "TEXT")
	private String bio;
	
	@Column(nullable = false)
	private String clinicName;
	
	@Column(name="clinic_address")
	private String clinicAddress;
	
	private double avgRating = 0.0;
	private Boolean isVerified;
	private Boolean isAvailable = true;
	
	@Column(nullable = false, updatable = false)
	private LocalDate createdAt;
	
	// Auto set createdAt
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDate.now();
    }
}
