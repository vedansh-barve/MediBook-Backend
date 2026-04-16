package com.medibook.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer reviewId;
	
	@Column(nullable = false, unique = true)
	private int appointmentId;
	
	@Column(nullable = false)
	private int patientId;
	
	@Column(nullable = false)
	private int providerId;
	
	@Column(nullable = false)
	private int rating;
	
	@Column(columnDefinition = "TEXT")
	private String comment;
	
	private LocalDate reviewDate;
	
	@Column(nullable = false)
	private Boolean isVerified = false;
	
	@Column(nullable = false)
	private Boolean isAnonymous = false;
	
	
}
