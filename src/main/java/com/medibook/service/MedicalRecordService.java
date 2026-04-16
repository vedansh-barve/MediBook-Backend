package com.medibook.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.medibook.dto.MedicalRecordDTO;

public interface MedicalRecordService {
	
	MedicalRecordDTO createRecord(MedicalRecordDTO dto);
//	
    Optional<MedicalRecordDTO> getRecordByAppointment(int appointmentId);
//    
    List<MedicalRecordDTO> getRecordsByPatient(int patientId);
//    
    List<MedicalRecordDTO> getRecordsByProvider(int providerId);
//    
    MedicalRecordDTO updateRecord(int recordId, MedicalRecordDTO dto);
//    
    void deleteRecord(int recordId);
//    
    Optional<MedicalRecordDTO> getRecordById(int recordId);
//    
    List<MedicalRecordDTO> getFollowUpRecords(LocalDate date);
//    
    int getRecordCount(int patientId);
//    
    void attachDocument(int recordId, String url);
}	
