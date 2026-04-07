package com.medibook.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDTO {

	private Integer slotId;
	private int providerId;
	private LocalDate date;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private int durationMinutes;
	private boolean isBooked;
	private boolean isBlocked;
	private String recurrence;
	
}
