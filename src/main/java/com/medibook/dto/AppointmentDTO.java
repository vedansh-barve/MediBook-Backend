package com.medibook.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDTO {

	private Integer appointmentId;

    @NotNull(message = "Patient ID is required")
    private Integer patientId;

    @NotNull(message = "Provider ID is required")
    private Integer providerId;

    @NotNull(message = "Slot ID is required")
    private Integer slotId;

    @NotBlank(message = "Service type is required")
    private String serviceType; // e.g., General Consultation, Follow-Up

    @NotNull(message = "Appointment date is required")
    @FutureOrPresent(message = "Appointment date must be today or in the future")
    private LocalDate appointmentDate;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    // Default status should be managed by the Service, but included here for updates
    private String status; 

    private String notes;

    @NotBlank(message = "Mode of consultation is required")
    private String modeOfConsultation; // In-Person or Teleconsultation
}
