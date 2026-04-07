package com.medibook.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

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

import com.medibook.dto.ScheduleDTO;
import com.medibook.dto.dtoRequest.SlotGenerationRequestDTO;
import com.medibook.service.ScheduleService;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

	ScheduleService scheduleService;
	
	public ScheduleController(ScheduleService scheduleService) {
		this.scheduleService = scheduleService;
	}
	
	@PostMapping("/add")
	public ResponseEntity<ScheduleDTO> addSlot(@RequestBody ScheduleDTO schedule){
		ScheduleDTO dto = scheduleService.addSlot(schedule);
		return ResponseEntity.ok(dto);	
	}
	
	@PostMapping("/add-all")
	public ResponseEntity<List<ScheduleDTO>> addBulkSlots(@RequestBody List<ScheduleDTO> dto){
		List<ScheduleDTO> savedSlots = scheduleService.addBulkSlots(dto);
        return new ResponseEntity<>(savedSlots, HttpStatus.CREATED);
	}
	
	@GetMapping("/all-slots")
	public ResponseEntity<List<ScheduleDTO>> getSlotsByProvider(@RequestParam int providerId){
		List<ScheduleDTO> slots = scheduleService.getSlotsByProvider(providerId);
        
        if (slots.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(slots);
	}
	
	@GetMapping
	public ResponseEntity<ScheduleDTO> getSlotById(@RequestParam int slotId){
		return scheduleService.getSlotById(slotId)
	            .map(dto -> new ResponseEntity<>(dto, HttpStatus.OK))
	            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}
	
	@GetMapping("/available")
	public ResponseEntity<List<ScheduleDTO>> getAvailableSlots(@RequestParam int providerId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
		List<ScheduleDTO> availableSlots = scheduleService.getAvailableSlots(providerId, date);
	    
	    if (availableSlots.isEmpty()) {
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
	    return new ResponseEntity<>(availableSlots, HttpStatus.OK);
	}
	
	@PatchMapping("/book")
	public ResponseEntity<String> bookSlot(@RequestParam int slotId){
		scheduleService.bookSlot(slotId);
		return ResponseEntity.ok("Slot Booked for slot id: " + slotId);
	}
	
	@PatchMapping("/unblock")
	public ResponseEntity<String> unblockSchedule(@RequestParam int slotId){
		scheduleService.unblockSlot(slotId);
        return ResponseEntity.ok("Slot UnBlock Successfully for slot id: " + slotId);
	}
	
	@PatchMapping("/block")
	public ResponseEntity<String> blockSchedule(@RequestParam int slotId){
		scheduleService.blockSlot(slotId);
		return ResponseEntity.ok("Slot Block Successfully for slot id: " + slotId);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ScheduleDTO> updateSchedule(@RequestParam int slotId, @RequestBody ScheduleDTO dto){
		ScheduleDTO updatedSlot = scheduleService.updateSlot(slotId, dto);
	    return ResponseEntity.ok(updatedSlot);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<Void> deleteSchedule(@RequestParam int slotId){
		scheduleService.deleteSlot(slotId);
	    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
	@PostMapping("/generate")
	public ResponseEntity<List<ScheduleDTO>> generateRecurring(@RequestBody SlotGenerationRequestDTO request) {
	    
		List<ScheduleDTO> createdSlots = scheduleService.generateRecurringSlots(
	            request.getProviderId(), 
	            request.getRecurrence(), 
	            request.getStartDate(), 
	            request.getEndDate()
	    );
	    
	    return new ResponseEntity<>(createdSlots, HttpStatus.CREATED);
	}
}
