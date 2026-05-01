package com.telus.assignment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

	 @Value("${spring.application.name}")
	 private String appName;

	 @Value("${app.customValue}")
	 private String customValue;

	public String getAppName() {
		return appName;
	}

	public String getCustomValue() {
		return customValue;
	}
}
