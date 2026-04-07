package com.medibook.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.medibook.dto.ScheduleDTO;
import com.medibook.entity.Schedule;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.repository.ScheduleRepository;

@Service
public class ScheduleServiceImpl implements ScheduleService{

	ScheduleRepository repository;
	
	public ScheduleServiceImpl(ScheduleRepository repository) {
		this.repository = repository;
	}
	
	@Override
	public ScheduleDTO addSlot(ScheduleDTO scheduleDto) {
		Schedule schedule = convertToEntity(scheduleDto);
		Schedule savedSchedule = repository.save(schedule);
		return convertToDTO(savedSchedule);
	}
	
	@Override
	public List<ScheduleDTO> addBulkSlots(List<ScheduleDTO> scheduleDto){
		List<Schedule> entities = scheduleDto.stream()
	            .map(this::convertToEntity)
	            .collect(Collectors.toList());

	    List<Schedule> savedEntities = repository.saveAll(entities);

	    return savedEntities.stream()
	            .map(this::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	@Override
	public List<ScheduleDTO> getSlotsByProvider(int providerId){
		List<Schedule> slots = repository.findByProviderId(providerId);

	    return slots.stream()
	            .map(this::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	@Override
	public Optional<ScheduleDTO> getSlotById(int slotId){
		Optional<Schedule> slotEntity = repository.findById(slotId);
	    return slotEntity.map(this::convertToDTO);
	}
	
	@Override
	public List<ScheduleDTO> getAvailableSlots(int providerId, LocalDate date){
		List<Schedule> availableSlots = repository.findAvailableByProviderAndDate(providerId, date);

	    return availableSlots.stream()
	            .map(this::convertToDTO)
	            .collect(Collectors.toList());
	}
	
	@Override
	public void bookSlot(int slotId) {
		Schedule slot = repository.findBySlotId(slotId)
				.orElseThrow(() -> new ResourceNotFoundException("Slot not found"));
		slot.setIsBooked(true);
		repository.save(slot);
	}
	
	@Override
	public void unblockSlot(int slotId) {
		Schedule slot = repository.findBySlotId(slotId)
	            .orElseThrow(() -> new RuntimeException("Slot not found with id: " + slotId));

	    slot.setIsBlocked(false);
	    repository.save(slot);
	}
	
	@Override
	public void blockSlot(int slotId) {
		Schedule slot = repository.findBySlotId(slotId)
	            .orElseThrow(() -> new RuntimeException("Slot not found with id: " + slotId));

	    slot.setIsBlocked(true);
	    repository.save(slot);
	}
	
	@Override
	public ScheduleDTO updateSlot(int slotId, ScheduleDTO dto) {
		Schedule existingSlot = repository.findById(slotId)
	            .orElseThrow(() -> new RuntimeException("Slot not found with id: " + slotId));
		
		existingSlot.setProviderId(dto.getProviderId());
	    existingSlot.setDate(dto.getDate());
	    existingSlot.setStartTime(dto.getStartTime());
	    existingSlot.setEndTime(dto.getEndTime());
	    existingSlot.setDurationMinutes(dto.getDurationMinutes());
	    existingSlot.setIsBooked(dto.isBooked());
	    existingSlot.setIsBlocked(dto.isBlocked());
	    existingSlot.setRecurrence(dto.getRecurrence());
	    
	    Schedule updatedEntity = repository.save(existingSlot);
	    return convertToDTO(updatedEntity);
	}
	
	@Override
	public void deleteSlot(int slotId) {
		if (!repository.existsById(slotId)) {
	        throw new ResourceNotFoundException("Slot not found with id: " + slotId);
	    }
	    
	    repository.deleteById(slotId);
	}
	
	
	
    @Override
    public List<ScheduleDTO> generateRecurringSlots(int providerId, String recurrence, LocalDate startDate, LocalDate endDate) {
        List<Schedule> newSlots = new ArrayList<>();
        
        LocalDate current = startDate;
        while (!current.isAfter(endDate)) {
            
            boolean shouldCreate = false;
            
            // Logical check based on the 'recurrence' string
            if ("DAILY".equalsIgnoreCase(recurrence)) {
                shouldCreate = true;
            } else if ("WEEKLY".equalsIgnoreCase(recurrence)) {
                // Standard weekly logic: Monday to Friday
                DayOfWeek dow = current.getDayOfWeek();
                if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY) {
                    shouldCreate = true;
                }
            }

            if (shouldCreate) {
                Schedule slot = new Schedule();
                slot.setProviderId(providerId);
                slot.setDate(current);
                slot.setStartTime(LocalDateTime.of(current, LocalTime.of(9, 0))); 
                slot.setEndTime(LocalDateTime.of(current, LocalTime.of(10, 0)));
                slot.setDurationMinutes(60);
                slot.setIsBooked(false);
                slot.setIsBlocked(false);
                slot.setRecurrence(recurrence); // Saving the recurrence type into the entity
                newSlots.add(slot);
            }
            
            current = current.plusDays(1);
        }

        return repository.saveAll(newSlots).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
	
	private ScheduleDTO convertToDTO(Schedule entity) {
	    ScheduleDTO dto = new ScheduleDTO();
	    dto.setSlotId(entity.getSlotId());
	    dto.setProviderId(entity.getProviderId());
	    dto.setDate(entity.getDate());
	    dto.setStartTime(entity.getStartTime());
	    dto.setEndTime(entity.getEndTime());
	    dto.setDurationMinutes(entity.getDurationMinutes());
	    dto.setBooked(entity.getIsBooked());
	    dto.setBlocked(entity.getIsBlocked());
	    dto.setRecurrence(entity.getRecurrence());
	    return dto;
	}
	
	private Schedule convertToEntity(ScheduleDTO dto) {
	    Schedule entity = new Schedule();
	    entity.setSlotId(dto.getSlotId());
	    entity.setProviderId(dto.getProviderId());
	    entity.setDate(dto.getDate());
	    entity.setStartTime(dto.getStartTime());
	    entity.setEndTime(dto.getEndTime());
	    entity.setDurationMinutes(dto.getDurationMinutes());
	    entity.setIsBooked(dto.isBooked());
	    entity.setIsBlocked(dto.isBlocked());
	    entity.setRecurrence(dto.getRecurrence());
	    return entity;
	}
	
}
