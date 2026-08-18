package com.security.simpleWorkSecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/simple")
public class SimpleController {
	
	@GetMapping
	public String simpleAPi() {
		return "This is a simple api..";
	}
}
