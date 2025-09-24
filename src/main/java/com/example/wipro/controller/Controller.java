package com.example.wipro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/app/v1/jenkins")
@RestController
public class Controller {
	@GetMapping
	public String index() {
		return "hai jenking";
		
	}
	

}
