package com.medibook.service;

import org.springframework.stereotype.Service;


import com.medibook.dto.ProviderDTO;
import com.medibook.entity.Provider;
import com.medibook.repository.ProviderRepository;

@Service
public class ProviderServiceImpl implements ProviderService{

	ProviderRepository repository;
	
	// constructor injection
	public ProviderServiceImpl(ProviderRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public ProviderDTO registerProvider(ProviderDTO providerDto) {
		
		// convert DTO to entity
		Provider provider = new Provider();
		provider.setUserId(providerDto.getUserId());
		provider.setSpecialization(providerDto.getSpecialization());
        provider.setQualification(providerDto.getQualification());
        provider.setExperienceYears(providerDto.getExperienceYears());
        provider.setBio(providerDto.getBio());
        provider.setClinicName(providerDto.getClinicName());
        provider.setClinicAddress(providerDto.getClinicAddress());
		
		provider.setIsVerified(false);
		provider.setAvgRating(0.0);
		provider.setIsAvailable(true);
		
		// save entity to DB
		Provider savedProvider = repository.save(provider);
		
		providerDto.setProviderId(savedProvider.getProviderId());
        providerDto.setIsVerified(savedProvider.getIsVerified());
        providerDto.setAvgRating(savedProvider.getAvgRating());
        providerDto.setIsAvailable(savedProvider.getIsAvailable());
        
        return providerDto;
		
	}
	
	
}
