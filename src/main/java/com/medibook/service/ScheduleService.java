package com.medibook.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.medibook.dto.ScheduleDTO;

public interface ScheduleService {

	ScheduleDTO addSlot(ScheduleDTO scheduleDto);
	
	List<ScheduleDTO> addBulkSlots(List<ScheduleDTO> scheduleDto);
//	
	List<ScheduleDTO> getSlotsByProvider(int providerId);
//	
	List<ScheduleDTO> getAvailableSlots(int providerId, LocalDate date);
//	
	Optional<ScheduleDTO> getSlotById(int slotId);
//	
	void bookSlot(int slotId);
//	
	void unblockSlot(int slotId);
//	
	void deleteSlot(int slotId);
//	
	ScheduleDTO updateSlot(int slotId, ScheduleDTO dto);
//	
	void blockSlot(int slotId);
//	
	List<ScheduleDTO> generateRecurringSlots(int id, String pattern, LocalDate start, LocalDate end);
	
	
}
