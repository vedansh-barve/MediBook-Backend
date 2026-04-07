package com.medibook.service;

import com.medibook.dto.ProviderDTO;

import java.util.List;
import java.util.Optional;

public interface ProviderService {

	ProviderDTO registerProvider(ProviderDTO provider);
	
	Optional<ProviderDTO> getProviderById(int id);
//	
	ProviderDTO getProviderByUserId(int userId);
//	
	List<ProviderDTO> getBySpecialization(String specialization);
//	
//	List<Provider> searchProviders(String );	
//	
	ProviderDTO updateProvider(int providerId, ProviderDTO provider);
//	
	void verifyProvider(int providerId);
//	
	void setAvailability(int providerId, boolean availability);
//	
	void deleteProvider(int providerId);
//	
	void updateRating(int providerId, double rating);
//	
	List<ProviderDTO> getAllProviders();
}
