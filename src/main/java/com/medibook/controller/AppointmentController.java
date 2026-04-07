package com.medibook.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medibook.dto.AppointmentDTO;
import com.medibook.service.AppointmentService;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

	AppointmentService appointmentService;
	
	public AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}
	
	@PostMapping("/book")
	public ResponseEntity<AppointmentDTO> bookAppointment(@RequestBody AppointmentDTO appointmentDTO){
		AppointmentDTO dto = appointmentService.bookAppointment(appointmentDTO);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
	}
	
	@GetMapping
    public ResponseEntity<AppointmentDTO> getById(@RequestParam int id) {
		return appointmentService.getById(id)
                .map(dto -> ResponseEntity.status(HttpStatus.ACCEPTED).body(dto))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
	
	@GetMapping("/patient")
	public ResponseEntity<List<AppointmentDTO>> getByPatient(@RequestParam int patientId) {
		List<AppointmentDTO> appointments = appointmentService.getByPatient(patientId);
        return ResponseEntity.status(HttpStatus.OK).body(appointments);
    }
	
	@GetMapping("/provider")
	public ResponseEntity<List<AppointmentDTO>> getByProvider(@RequestParam int providerId){
		List<AppointmentDTO> appointments = appointmentService.getByProvider(providerId);
        return ResponseEntity.status(HttpStatus.OK).body(appointments);
	}
	
	@GetMapping("/provider/date")
	public ResponseEntity<List<AppointmentDTO>> getByProviderAndDate(@RequestParam int providerId, @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
		List<AppointmentDTO> appointments = appointmentService.getByProviderAndDate(providerId, date);
		return ResponseEntity.status(HttpStatus.OK).body(appointments);
	}
	
	@PatchMapping("/cancel")
	public ResponseEntity<String> cancelAppointment(@RequestParam int id){
		appointmentService.cancelAppointment(id);
		return ResponseEntity.status(HttpStatus.OK).body("Appointment Cancel Succesfully");
	}
	
	@PatchMapping("/reschedule")
	public ResponseEntity<AppointmentDTO> rescheduleAppointment(@RequestParam int appointmentId, @RequestParam int slotId){
		AppointmentDTO updatedDto = appointmentService.rescheduleAppointment(appointmentId, slotId);
	    return ResponseEntity.status(HttpStatus.OK).body(updatedDto);
	}
	
	@PatchMapping("/complete")
	public ResponseEntity<String> completeAppointment(@RequestParam int appointmentId){
		appointmentService.completeAppointment(appointmentId);
		return ResponseEntity.status(HttpStatus.OK).body("Appointment " + appointmentId + " marked as Completed.");
	}
	
	@PatchMapping("/update-status")
	public ResponseEntity<String> updateStatus(@RequestParam int appointmentId, @RequestParam String status) {
		String newStatus = appointmentService.updateStatus(appointmentId, status);
        return ResponseEntity.status(HttpStatus.OK).body("Appointment status updated to: " + newStatus);
	}
	
	@GetMapping("/upcoming-patient")
	public ResponseEntity<List<AppointmentDTO>> getUpcomingByPatient(@RequestParam int patientId) {
		return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getUpcomingByPatient(patientId));
    }
	
	@GetMapping("/count-appointment")
	public ResponseEntity<Integer> getAppointmentCount(@RequestParam int providerId) {
        int count = appointmentService.getAppointmentCount(providerId);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }
}
