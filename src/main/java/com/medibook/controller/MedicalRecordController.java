package com.medibook.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medibook.dto.MedicalRecordDTO;
import com.medibook.dto.dtoRequest.RecordAttachDocumentDTO;
import com.medibook.service.MedicalRecordService;

@RestController
@RequestMapping("/medical-records")
public class MedicalRecordController {
	
	private MedicalRecordService service;
	
	public MedicalRecordController(MedicalRecordService service) {
		this.service = service;
	}

	@PostMapping("/create")
    public ResponseEntity<MedicalRecordDTO> createRecord(@RequestBody MedicalRecordDTO recordDto) {
        MedicalRecordDTO created = service.createRecord(recordDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
	
	@GetMapping("/appointment")
    public ResponseEntity<MedicalRecordDTO> getByAppointment(@RequestParam int appointmentId) {
        return service.getRecordByAppointment(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
	@GetMapping("/patient")
    public ResponseEntity<List<MedicalRecordDTO>> getByPatient(@RequestParam int patientId) {
        List<MedicalRecordDTO> records = service.getRecordsByPatient(patientId);
        
        if (records.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(records);
    }
	
	@GetMapping("/provider")
    public ResponseEntity<List<MedicalRecordDTO>> getByProvider(@RequestParam int providerId) {
        List<MedicalRecordDTO> records = service.getRecordsByProvider(providerId);
        
        if (records.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(records);
    }
	
	@PutMapping("/update")
    public ResponseEntity<MedicalRecordDTO> updateRecord(@RequestParam int recordId, 
    		@RequestBody MedicalRecordDTO recordDto) {
        
        MedicalRecordDTO updated = service.updateRecord(recordId, recordDto);
        return ResponseEntity.ok(updated);
    }
	
	@GetMapping
    public ResponseEntity<MedicalRecordDTO> getById(@RequestParam int recordId) {
        return service.getRecordById(recordId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
	@GetMapping("/follow-ups")
    public ResponseEntity<List<MedicalRecordDTO>> getFollowUps(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        
        List<MedicalRecordDTO> followUps = service.getFollowUpRecords(date);
        
        if (followUps.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(followUps);
    }
	
	@GetMapping("/count")
    public ResponseEntity<Integer> getRecordCount(@RequestParam int patientId) {
        int count = service.getRecordCount(patientId);
        return ResponseEntity.ok(count);
    }
	
	@PatchMapping("/attach")
    public ResponseEntity<Void> attachDocument(
            @RequestBody RecordAttachDocumentDTO dto) {
        
        service.attachDocument(dto.getRecordId(), dto.getUrl());
        return ResponseEntity.ok().build();
    }
	
	@DeleteMapping("/delete")
    public ResponseEntity<Void> deleteRecord(@RequestParam int recordId) {
        service.deleteRecord(recordId);
        return ResponseEntity.noContent().build();
    }
}
