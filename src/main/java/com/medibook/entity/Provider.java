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
	Integer providerId;
	
	@Column(nullable = false, unique = true)
	int userId;
	
	@Column(nullable = false)
	String specialization; // E.g Cardiology, Pediatrics
	
	@Column(nullable = false)
	String qualification;
	
	@Column(nullable = false)
	int experienceYears;
	
	@Column(columnDefinition = "TEXT")
	String bio;
	
	@Column(nullable = false)
	String clinicName;
	
	@Column(name="clinic_address")
	String clinicAddress;
	
	double avgRating = 0.0;
	Boolean isVerified;
	Boolean isAvailable = true;
	
	@Column(nullable = false, updatable = false)
	LocalDate createdAt;
	
	// Auto set createdAt
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDate.now();
    }
}
