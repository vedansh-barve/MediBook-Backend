package com.medibook.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.medibook.dto.MedicalRecordDTO;
import com.medibook.entity.MedicalRecord;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.repository.MedicalRecordRepository;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService{

	private MedicalRecordRepository repository;
	
	public MedicalRecordServiceImpl(MedicalRecordRepository repository) {
		this.repository = repository;
	}
	
	
	@Override
	public MedicalRecordDTO createRecord(MedicalRecordDTO dto) {
		
		MedicalRecord record = convertToEntity(dto);
        record.setCreatedAt(LocalDateTime.now());
        MedicalRecord savedRecord = repository.save(record);
        return convertToDTO(savedRecord);
    }
	
	@Override
	public Optional<MedicalRecordDTO> getRecordByAppointment(int appointmentId){
		return repository.findByAppointmentId(appointmentId)
	            .map(this::convertToDTO);
	}
	
	@Override
	public List<MedicalRecordDTO> getRecordsByPatient(int patientId) {

	    List<MedicalRecord> records = repository.findByPatientIdOrderByCreatedAtDesc(patientId);
	    return records.stream()
	                  .map(this::convertToDTO)
	                  .collect(Collectors.toList());
	}
	
	@Override
	public List<MedicalRecordDTO> getRecordsByProvider(int providerId) {

	    List<MedicalRecord> records = repository.findByProviderId(providerId);
	    
	    return records.stream()
	                  .map(this::convertToDTO)
	                  .collect(Collectors.toList());
	}
	
	@Override
	public MedicalRecordDTO updateRecord(int recordId, MedicalRecordDTO dto) {
	    MedicalRecord existingRecord = repository.findById(recordId)
	            .orElseThrow(() -> new RuntimeException("Medical Record not found for ID: " + recordId));


	    existingRecord.setDiagnosis(dto.getDiagnosis());
	    existingRecord.setPrescription(dto.getPrescription());
	    existingRecord.setNotes(dto.getNotes());
	    existingRecord.setFollowUpDate(dto.getFollowUpDate());
	    
	    existingRecord.setUpdatedAt(LocalDateTime.now());

	    MedicalRecord updatedEntity = repository.save(existingRecord);
	    return convertToDTO(updatedEntity);
	}
	
	@Override
	public Optional<MedicalRecordDTO> getRecordById(int recordId) {
	    return repository.findById(recordId)
	            .map(this::convertToDTO);
	}
	
	@Override
	public List<MedicalRecordDTO> getFollowUpRecords(LocalDate date) {

	    List<MedicalRecord> records = repository.findByFollowUpDate(date);
	    
	    return records.stream()
	                  .map(this::convertToDTO)
	                  .collect(Collectors.toList());
	}
	
	@Override
	public int getRecordCount(int patientId) {
	    return repository.countByPatientId(patientId);
	}
	
	@Override
	public void attachDocument(int recordId, String url) {

	    MedicalRecord record = repository.findById(recordId)
	            .orElseThrow(() -> new ResourceNotFoundException("Medical Record not found for ID: " + recordId));
	    
	    record.setAttachmentUrl(url);
	    record.setUpdatedAt(LocalDateTime.now());
	    
	    repository.save(record);
	}
	
	@Override
	public void deleteRecord(int recordId) {
	    if (repository.existsById(recordId)) {
	        repository.deleteById(recordId);
	    } else {
	        throw new ResourceNotFoundException("Medical Record not found for ID: " + recordId);
	    }
	}
	
	private MedicalRecordDTO convertToDTO(MedicalRecord entity) {
        MedicalRecordDTO dto = new MedicalRecordDTO();
        dto.setRecordId(entity.getRecordId());
        dto.setAppointmentId(entity.getAppointmentId());
        dto.setPatientId(entity.getPatientId());
        dto.setProviderId(entity.getProviderId());
        dto.setDiagnosis(entity.getDiagnosis());
        dto.setPrescription(entity.getPrescription());
        dto.setNotes(entity.getNotes());
        dto.setAttachmentUrl(entity.getAttachmentUrl());
        dto.setFollowUpDate(entity.getFollowUpDate());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }

    // Helper method to convert DTO to Entity
    private MedicalRecord convertToEntity(MedicalRecordDTO dto) {
        MedicalRecord entity = new MedicalRecord();
        // recordId is typically auto-generated, so we don't set it for new records
        entity.setAppointmentId(dto.getAppointmentId());
        entity.setPatientId(dto.getPatientId());
        entity.setProviderId(dto.getProviderId());
        entity.setDiagnosis(dto.getDiagnosis());
        entity.setPrescription(dto.getPrescription());
        entity.setNotes(dto.getNotes());
        entity.setAttachmentUrl(dto.getAttachmentUrl());
        entity.setFollowUpDate(dto.getFollowUpDate());
        return entity;
    }
}
