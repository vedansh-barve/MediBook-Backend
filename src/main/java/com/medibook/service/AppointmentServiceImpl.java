package com.medibook.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.medibook.dto.AppointmentDTO;
import com.medibook.entity.Appointment;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService{

	AppointmentRepository repository;
	
	public AppointmentServiceImpl(AppointmentRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public AppointmentDTO bookAppointment(AppointmentDTO appointmentDto) {
		
		Appointment appointment = convertToEntity(appointmentDto);
        appointment.setStatus("Scheduled");
        
        Appointment savedAppointment = repository.save(appointment);
        return convertToDto(savedAppointment);
	}
	
	@Override
	public Optional<AppointmentDTO> getById(int appointmentId){
		return repository.findById(appointmentId)
	            .map(this::convertToDto);
	}
	
	@Override
	public List<AppointmentDTO> getByPatient(int patientId){
		List<Appointment> appointments = repository.findByPatientId(patientId);
	    
	    return appointments.stream()
	            .map(this::convertToDto)
	            .collect(Collectors.toList());
	}
	
	@Override
	public List<AppointmentDTO> getByProvider(int providerId){
		List<Appointment> appointments = repository.findByProviderId(providerId);
		
		return appointments.stream()
				.map(this::convertToDto)
				.collect(Collectors.toList());
	}
	
	@Override
	public List<AppointmentDTO> getByProviderAndDate(int providerId, LocalDate date){
		List<Appointment> appointments = repository.findByProviderIdAndAppointmentDate(providerId, date);
	    
		return appointments.stream()
	            .map(this::convertToDto)
	            .collect(Collectors.toList());
	}
	
	@Override
	public void cancelAppointment(int appointmentId){
		Appointment appointment = repository.findById(appointmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found for id: " + appointmentId));
		appointment.setStatus("Cancelled");
		repository.save(appointment);
	}
	
	@Override
	public AppointmentDTO rescheduleAppointment(int appointmentId, int slotId) {
		Appointment appointment = repository.findById(appointmentId)
	            .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + appointmentId));
		
		appointment.setSlotId(slotId);
		
		//Keep status as 'Scheduled'
		appointment.setStatus("Scheduled");
		appointment.setUpdatedAt(LocalDateTime.now()); // Update the timestamp
		
		Appointment updatedAppointment = repository.save(appointment);
	    return convertToDto(updatedAppointment);
	}
	
	@Override
	public void completeAppointment(int appointmentId) {
		Appointment appointment = repository.findById(appointmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + appointmentId));
		
		if (!"Scheduled".equalsIgnoreCase(appointment.getStatus())) {
	        throw new IllegalStateException("Only scheduled appointments can be marked as completed");
	    }
		
		appointment.setStatus("Completed");
	    appointment.setUpdatedAt(LocalDateTime.now());
	    
	    repository.save(appointment);
	}
	
	@Override
	public String updateStatus(int appointmentId, String status) {
		Appointment appointment = repository.findById(appointmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + appointmentId));
		
		List<String> validStatuses = List.of("Scheduled", "Completed", "Cancelled", "No-Show");
	    if (!validStatuses.contains(status)) {
	        throw new IllegalArgumentException("Invalid status. Must be one of: " + validStatuses);
	    }
		
	    appointment.setStatus(status);
	    appointment.setUpdatedAt(LocalDateTime.now());
	    repository.save(appointment);

	    return appointment.getStatus();
	}
	
	@Override
	public List<AppointmentDTO> getUpcomingByPatient(int patientId){
		List<Appointment> upcoming = repository.findUpcomingByPatientId(patientId, LocalDate.now());
        return upcoming.stream()
        		.map(this::convertToDto)
        		.collect(Collectors.toList());		
	}
	
	@Override
	public int getAppointmentCount(int providerId) {
		return repository.countByProviderId(providerId);
	}
	
	private AppointmentDTO convertToDto(Appointment entity) {
        AppointmentDTO dto = new AppointmentDTO();
        dto.setAppointmentId(entity.getAppointmentId());
        dto.setPatientId(entity.getPatientId());
        dto.setProviderId(entity.getProviderId());
        dto.setSlotId(entity.getSlotId());
        dto.setServiceType(entity.getServiceType());
        dto.setAppointmentDate(entity.getAppointmentDate());
        dto.setStartTime(entity.getStartTime());
        dto.setEndTime(entity.getEndTime());
        dto.setStatus(entity.getStatus());
        dto.setNotes(entity.getNotes());
        dto.setModeOfConsultation(entity.getModeOfConsultation());
        return dto;
    }

    private Appointment convertToEntity(AppointmentDTO dto) {
        Appointment entity = new Appointment();
        entity.setAppointmentId(dto.getAppointmentId());
        entity.setPatientId(dto.getPatientId());
        entity.setProviderId(dto.getProviderId());
        entity.setSlotId(dto.getSlotId());
        entity.setServiceType(dto.getServiceType());
        entity.setAppointmentDate(dto.getAppointmentDate());
        entity.setStartTime(dto.getStartTime());
        entity.setEndTime(dto.getEndTime());
        entity.setStatus(dto.getStatus());
        entity.setNotes(dto.getNotes());
        entity.setModeOfConsultation(dto.getModeOfConsultation());
        return entity;
    }
}
