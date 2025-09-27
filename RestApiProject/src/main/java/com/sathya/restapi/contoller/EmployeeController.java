package com.sathya.restapi.contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@GetMapping ("/greet")
	public String greeting() 
	{
		return "welcome to REST Apis";
	}	
}