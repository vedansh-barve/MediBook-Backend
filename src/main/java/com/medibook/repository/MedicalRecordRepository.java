package com.medibook.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.medibook.entity.MedicalRecord;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {

	Optional<MedicalRecord> findByAppointmentId(int appointmentId);

    List<MedicalRecord> findByPatientId(int patientId);

    List<MedicalRecord> findByProviderId(int providerId);

    List<MedicalRecord> findByPatientIdOrderByCreatedAtDesc(int patientId);

    List<MedicalRecord> findByFollowUpDate(LocalDate date);

    int countByPatientId(int patientId);

    void deleteByRecordId(int recordId);
	
}
