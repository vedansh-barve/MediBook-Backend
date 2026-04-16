package com.medibook.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medibook.dto.ReviewDTO;
import com.medibook.service.ReviewService;

import jakarta.persistence.PreUpdate;

@RestController
@RequestMapping("/review")
public class ReviewController {

	private ReviewService reviewService;
	
	public ReviewController(ReviewService reviewService) {
		this.reviewService = reviewService;
	}
	
	@PostMapping("/add")
	public ResponseEntity<ReviewDTO> addReview(@RequestBody ReviewDTO reviewDto){
		ReviewDTO dto = reviewService.addReview(reviewDto);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
	}
	
	@GetMapping("/provider")
	public ResponseEntity<List<ReviewDTO>> getByProvider(@RequestParam int providerId) {
        List<ReviewDTO> reviews = reviewService.getByProvider(providerId);
        return ResponseEntity.status(HttpStatus.OK).body(reviews);
    }
	
	@GetMapping("/patient")
	public ResponseEntity<List<ReviewDTO>> getByPatient(@RequestParam int patientId) {
        List<ReviewDTO> dto = reviewService.getByPatient(patientId);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }
	
	@GetMapping("/appointment")
    public ResponseEntity<ReviewDTO> getByAppointment(@RequestParam int appointmentId) {
        return reviewService.getByAppointment(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
	@PutMapping("/update")
    public ResponseEntity<ReviewDTO> updateReview(@RequestParam int reviewId, @RequestBody ReviewDTO reviewDto) {
        ReviewDTO updated = reviewService.updateReview(reviewId, reviewDto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(updated);
    }
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteReview(@RequestParam int reviewId){
		reviewService.deleteReview(reviewId);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Deleted Successfully");
	}
	
	@GetMapping("/avg-rating")
    public ResponseEntity<Double> getAvgRating(@RequestParam int providerId) {
        Double avgRating = reviewService.getAvgRating(providerId);
        return ResponseEntity.status(HttpStatus.OK).body(avgRating);
    }
	
	@GetMapping("/count")
    public ResponseEntity<Integer> getReviewCount(@RequestParam int providerId) {
        int count = reviewService.getReviewCount(providerId);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }
	
	@GetMapping("/all")
    public ResponseEntity<List<ReviewDTO>> getAllReviews() {
        List<ReviewDTO> reviews = reviewService.getAllReviews();
        return ResponseEntity.status(HttpStatus.OK).body(reviews);
    }
}
