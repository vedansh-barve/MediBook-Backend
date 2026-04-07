package com.medibook.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medibook.entity.Provider;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, Integer> {

	Provider findByUserId(int id);
	
	List<Provider> findBySpecialization(String specialization);
	
	Optional<Provider> findByProviderId(int providerId);
	
	List<Provider> findByIsVerified(boolean verified);
	
	List<Provider> findByIsAvailable(boolean available);
	
	@Query("SELECT p FROM Provider p WHERE p.specialization LIKE %:query% OR p.clinicName LIKE %:query%")
    List<Provider> searchByNameOrSpecialization(@Param("query") String query);
	
	List<Provider> findByClinicAddress(String address);
	
	int countBySpecialization(String specialization);
}
