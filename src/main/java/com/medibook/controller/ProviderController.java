package com.medibook.controller;

import java.util.List;
import java.util.Optional;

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

import com.medibook.dto.ProviderDTO;
import com.medibook.service.ProviderService;


@RestController
@RequestMapping("/provider")
public class ProviderController {
	
	private final ProviderService providerService;
	
	public ProviderController(ProviderService providerService) {
		this.providerService = providerService; 
	}

	@PostMapping("/add")
	public ResponseEntity<ProviderDTO> registerProvider(@RequestBody ProviderDTO providerDto){
		ProviderDTO savedProvider = providerService.registerProvider(providerDto);
		System.out.println(providerDto.getClinicName());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(savedProvider);
	}
	
	@GetMapping
	public ResponseEntity<ProviderDTO> getProviderById(@RequestParam int id){
		Optional<ProviderDTO> provider = providerService.getProviderById(id);
		 return provider
	                .map(dto -> new ResponseEntity<>(dto, HttpStatus.OK))
	                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}
	
	@GetMapping("/user-id")
	public ResponseEntity<ProviderDTO> getProviderByUserId(@RequestParam int userId){
		ProviderDTO dto = providerService.getProviderByUserId(userId);
		return ResponseEntity.ok(dto);
	}
	
	@GetMapping("/specialization")
	public ResponseEntity<List<ProviderDTO>> getProviderBySpecialization(@RequestParam String specialization){
		List<ProviderDTO> dto = providerService.getBySpecialization(specialization);
		return ResponseEntity.ok(dto);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ProviderDTO> updateProvider(@RequestParam int providerId, @RequestBody ProviderDTO providerDto){
		ProviderDTO dto = providerService.updateProvider(providerId, providerDto);
		return ResponseEntity.ok(dto);
	}
	
	@PatchMapping("/verify")
	public ResponseEntity<String> verifyProvider(@RequestParam int providerId){
		providerService.verifyProvider(providerId);
		return ResponseEntity.ok("Provider Verified Successfully");
	}
	
	@PatchMapping("/availability")
	public ResponseEntity<String> setAvailability(@RequestParam int providerId, @RequestParam boolean availability){
		providerService.setAvailability(providerId, availability);
		return ResponseEntity.ok("Provider Availabilty Set Successfully");
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteProvider(@RequestParam int providerId){
		providerService.deleteProvider(providerId);
		return ResponseEntity.ok("Provider Deleted Successfully");
	}
	
	@PatchMapping("/update-rating")
	public ResponseEntity<String> updateRating(@RequestParam int providerId, @RequestParam double rating){
		providerService.updateRating(providerId, rating);
		return ResponseEntity.ok("Provider Rating Updated Successfully");
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<ProviderDTO>> getAllProvider(){
		List<ProviderDTO> providerDto = providerService.getAllProviders();
		return ResponseEntity.ok(providerDto);
	}
}
