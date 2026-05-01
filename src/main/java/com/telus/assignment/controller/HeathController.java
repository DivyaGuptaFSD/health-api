package com.telus.assignment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telus.assignment.record.HealthResponse;
import com.telus.assignment.service.HealthService;

@RestController
public class HeathController {

	private final HealthService healthService;

    public HeathController(HealthService healthService) {
		this.healthService = healthService;
	}

	@GetMapping("/health/details")
    public ResponseEntity<HealthResponse> getHealthDetails() {
    	 HealthResponse response = healthService.getHealthDetails();
         return ResponseEntity.ok(response);
    }
	
}
