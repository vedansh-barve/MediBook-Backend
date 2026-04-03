package com.medibook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProviderDTO {

    private Integer providerId;
    private int userId;
    private String specialization;
    private String qualification;
    private int experienceYears;
    private String bio;
    private String clinicName;
    private String clinicAddress;
    private double avgRating;
    private Boolean isVerified;
    private Boolean isAvailable;
	public ProviderDTO(int userId, String specialization, String qualification, int experienceYears, String bio,
			String clinicName, String clinicAddress, double avgRating, Boolean isVerified, Boolean isAvailable) {
		super();
		this.userId = userId;
		this.specialization = specialization;
		this.qualification = qualification;
		this.experienceYears = experienceYears;
		this.bio = bio;
		this.clinicName = clinicName;
		this.clinicAddress = clinicAddress;
		this.avgRating = avgRating;
		this.isVerified = isVerified;
		this.isAvailable = isAvailable;
	}
    
    
    
}