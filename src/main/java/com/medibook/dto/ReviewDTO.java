package com.medibook.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDTO {
	
	private Integer reviewId;
    private Integer appointmentId;
    private Integer patientId;
    private Integer providerId;
    private int rating;
    private String comment;
    private LocalDate reviewDate;
    private boolean isVerified;
    private boolean isAnonymous;
}
