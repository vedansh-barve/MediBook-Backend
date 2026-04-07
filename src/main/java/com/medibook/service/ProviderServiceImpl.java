package com.medibook.service;

import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


import com.medibook.dto.ProviderDTO;
import com.medibook.entity.Provider;
import com.medibook.exception.ResourceNotFoundException;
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
		
        Provider provider = convertToEntity(providerDto);
        
        // Business Rules from Case Study
        provider.setIsVerified(false);
        provider.setAvgRating(0.0);
        provider.setIsAvailable(true);
        
        Provider savedProvider = repository.save(provider);
        return convertToDTO(savedProvider);
		
	}
	
	
	@Override
	public Optional<ProviderDTO> getProviderById(int id) {
	    Optional<Provider> provider = repository.findByProviderId(id);
	    return provider.map(this::convertToDTO);
	}
	
	@Override
	public ProviderDTO getProviderByUserId(int userId) {
		Provider provider = repository.findByUserId(userId);
	    if (provider == null) {
	        throw new ResourceNotFoundException("Provider not found for userId: " + userId);
	    }
	    return convertToDTO(provider);
	}
	
	@Override
	public List<ProviderDTO> getBySpecialization(String specialization){
		return repository.findBySpecialization(specialization).stream().map(this::convertToDTO).collect(Collectors.toList());
	}
	
	@Override
	public ProviderDTO updateProvider(int providerId, ProviderDTO providerDto) {
		Provider existingProvider = repository.findByProviderId(providerId)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with ID: " + providerId));

        // Update allowed fields only
        existingProvider.setSpecialization(providerDto.getSpecialization());
        existingProvider.setQualification(providerDto.getQualification());
        existingProvider.setExperienceYears(providerDto.getExperienceYears());
        existingProvider.setBio(providerDto.getBio());
        existingProvider.setClinicName(providerDto.getClinicName());
        existingProvider.setClinicAddress(providerDto.getClinicAddress());
        existingProvider.setIsAvailable(providerDto.getIsAvailable());

        // Note: isVerified and avgRating are handled by specific methods below
        Provider updatedProvider = repository.save(existingProvider);
        return convertToDTO(updatedProvider);
	}
	
	@Override
	public void verifyProvider(int providerId) {
		Provider provider = repository.findByProviderId(providerId)
				.orElseThrow(() -> new ResourceNotFoundException("Provider not found with ID: " + providerId));
		
		provider.setIsVerified(true);
		repository.save(provider);
	}
	
	@Override
	public void setAvailability(int providerId, boolean availability) {
		Provider provider = repository.findByProviderId(providerId)
				.orElseThrow(() -> new ResourceNotFoundException("Provider not found with ID: " + providerId));
		provider.setIsAvailable(availability);
		repository.save(provider);
	}
	
	@Override
	public void deleteProvider(int providerId) {
		Provider provider = repository.findByProviderId(providerId)
				.orElseThrow(() -> new ResourceNotFoundException("Provider not found with ID: " + providerId));
		repository.delete(provider);
	}
	
	@Override
	public void updateRating(int providerId, double rating) {
		Provider provider = repository.findByProviderId(providerId)
				.orElseThrow(() -> new ResourceNotFoundException("Provider not found with ID: " + providerId));
		provider.setAvgRating(rating);
		repository.save(provider);
	}
	
	@Override
	public List<ProviderDTO> getAllProviders(){
		return repository.findAll()
	            .stream()
	            .map(this::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	private ProviderDTO convertToDTO(Provider provider) {
        ProviderDTO dto = new ProviderDTO();
        dto.setProviderId(provider.getProviderId());
        dto.setUserId(provider.getUserId());
        dto.setSpecialization(provider.getSpecialization());
        dto.setQualification(provider.getQualification());
        dto.setExperienceYears(provider.getExperienceYears());
        dto.setBio(provider.getBio());
        dto.setClinicName(provider.getClinicName());
        dto.setClinicAddress(provider.getClinicAddress());
        dto.setAvgRating(provider.getAvgRating());
        dto.setIsVerified(provider.getIsVerified());
        dto.setIsAvailable(provider.getIsAvailable());
        return dto;
    }

    private Provider convertToEntity(ProviderDTO dto) {
        Provider provider = new Provider();
        provider.setUserId(dto.getUserId());
        provider.setSpecialization(dto.getSpecialization());
        provider.setQualification(dto.getQualification());
        provider.setExperienceYears(dto.getExperienceYears());
        provider.setBio(dto.getBio());
        provider.setClinicName(dto.getClinicName());
        provider.setClinicAddress(dto.getClinicAddress());
        return provider;
    }
	
}
