package com.application.management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class WebController {

	@GetMapping("/")
	public String getIndex() {
		return "index";
	}
	
	@GetMapping("/dashboard")
	public String getDashboard() {
		return "dashboard2";
	}
		
	@GetMapping("/changePassword")
	public String getChangePassword() {
		return "changePassword";
	}
	
	@GetMapping("/reports")
	public String getReports() {
		return "reports";
	}
	
	@GetMapping("/modals")
	public String getModals() {
		return "modal";
	}
}
