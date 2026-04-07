package com.medibook.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.medibook.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {

	List<Schedule> findByProviderId(int providerId);
	
	List<Schedule> findByProviderIdAndDate(int id, LocalDate date);
	
	@Query("SELECT s FROM Schedule s WHERE s.providerId = ?1 AND s.date = ?2 AND s.isBooked = false AND s.isBlocked = false")
	List<Schedule> findAvailableByProviderAndDate(int providerId, LocalDate date);
	
	Optional<Schedule>findBySlotId(int slotId);
	
	List<Schedule> findByDateBetween(LocalDate start, LocalDate end);
	
	long countAvailableByProviderId(int providerId);
	
	void deleteBySlotId(int slotId);
}
