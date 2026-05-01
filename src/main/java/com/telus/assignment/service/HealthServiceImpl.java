package com.telus.assignment.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.telus.assignment.config.AppConfig;
import com.telus.assignment.record.HealthResponse;

@Service
public class HealthServiceImpl implements HealthService{
	
	AppConfig appConfig;

	public HealthServiceImpl(AppConfig appConfig) {
		super();
		this.appConfig = appConfig;
	}

	@Override
	public HealthResponse getHealthDetails() {
		String buildVersion = System.getenv("BUILD_VERSION");
		return new HealthResponse(appConfig.getAppName(),buildVersion != null ? buildVersion : "NOT_SET",Instant.now().toString(),appConfig.getCustomValue());
				
	}

}
