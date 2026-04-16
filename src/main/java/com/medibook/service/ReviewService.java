package com.medibook.service;

import java.util.List;
import java.util.Optional;

import com.medibook.dto.ReviewDTO;

public interface ReviewService {

	ReviewDTO addReview(ReviewDTO reviewDto);
	
	List<ReviewDTO> getByProvider(int providerId);
//	
	List<ReviewDTO> getByPatient(int patientId);
//	
	Optional<ReviewDTO> getByAppointment(int appointmentId);
//	
	ReviewDTO updateReview(int reviewId, ReviewDTO reviewDto);
//	
	void deleteReview(int reviewId);
//	
	Double getAvgRating(int providerId);
//	
	int getReviewCount(int providerId);
//	
	List<ReviewDTO> getAllReviews();
	
}
