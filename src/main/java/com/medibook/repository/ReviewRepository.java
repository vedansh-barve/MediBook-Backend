package com.medibook.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medibook.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Integer> {
	
	List<Review> findByProviderId(int providerId);
	
	List<Review> findByPatientId(int patientId);
	
	Optional<Review> findByAppointmentId(int appointmentId);
	
	@Query("SELECT COALESCE(AVG(r.rating), 0) FROM Review r WHERE r.providerId = :providerId")
	Double avgRatingByProviderId(@Param("providerId") int providerId);
	
	List<Review> findByRating(int rating);
	
	int countByProviderId(int providerId);
	
	boolean existsByAppointmentId(int appointmentId);
	
	void deleteByReviewId(int reviewId);
}
