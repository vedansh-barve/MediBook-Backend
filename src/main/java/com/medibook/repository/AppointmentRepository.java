package com.medibook.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.medibook.entity.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

	List<Appointment> findByPatientId(int patientId);
	
	List<Appointment> findByProviderId(int providerId);
	
	Optional<Appointment> findBySlotId(int slotId);
	
	List<Appointment> findByStatus(String status);
	
	List<Appointment> findByProviderIdAndAppointmentDate(int providerId, LocalDate date);
	
	@Query("SELECT a FROM Appointment a WHERE a.patientId = :patientId AND a.appointmentDate >= :date")
	List<Appointment> findUpcomingByPatientId(@Param("patientId") int patientId, @Param("date") LocalDate date);
	
	int countByProviderId(int providerId);
	
	Optional<Appointment> findByAppointmentId(int appointmentId);
}
