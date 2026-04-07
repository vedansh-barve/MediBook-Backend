package com.medibook.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.medibook.dto.AppointmentDTO;

public interface AppointmentService {

	AppointmentDTO bookAppointment(AppointmentDTO appointment);
	
	Optional<AppointmentDTO> getById(int appointmentId);
//	
	List<AppointmentDTO> getByPatient(int patientId);
//	
	List<AppointmentDTO> getByProvider(int providerId);
//	
	List<AppointmentDTO> getByProviderAndDate(int providerId, LocalDate date);
//	
	void cancelAppointment(int appointmentId);
//	
	AppointmentDTO rescheduleAppointment(int appointmentId, int slotId);
//	
	void completeAppointment(int appointmentId);
//	
	String updateStatus(int appointmentId, String status);
//	
	List<AppointmentDTO> getUpcomingByPatient(int patientId);
//	
	int getAppointmentCount(int appointmentId);
}
