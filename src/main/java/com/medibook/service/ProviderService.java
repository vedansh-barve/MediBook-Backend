package com.medibook.service;

import com.medibook.dto.ProviderDTO;

import java.util.List;
import java.util.Optional;

public interface ProviderService {

	ProviderDTO registerProvider(ProviderDTO provider);
	
//	Optional<Provider> getProviderById(int id);
//	
//	Provider getProviderByUserId(int userId);
//	
//	List<Provider> getBySpecialization(String specialization);
//	
//	List<Provider> searchProviders(String );
//	
//	List<Provider> updateProvider(int providerId, Provider provider);
//	
//	void verifyProvider(int probiderId);
//	
//	void setAvailability(int providerId, boolean availability);
//	
//	void deleteProvider(int providerId);
//	
//	void updateRating(int providerId, double rating);
//	
//	List<Provider> getAllProviders();
}
