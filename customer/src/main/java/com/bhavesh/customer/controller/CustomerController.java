package com.bhavesh.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CustomerController {
	
	@Autowired
	private RestTemplate restTemplate;

	@GetMapping("/callOtherService")
	public String callOtherService() {
		//String response = restTemplate.getForObject("http://other-service-name/endpoint", String.class);
		return "Testing Microservice";
	}

}
