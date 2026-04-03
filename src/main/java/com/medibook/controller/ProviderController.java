package com.medibook.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
}
