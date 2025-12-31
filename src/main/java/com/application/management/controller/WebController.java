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
	
	@GetMapping("/users")
	public String getManageUsers() {
		return "manageUsers";
	}
	
	@GetMapping("/changePassword")
	public String getChangePassword() {
		return "changePassword";
	}
	
	@GetMapping("/projects")
	public String getManageProjects() {
		return "manageProjects";		
	}
	
	@GetMapping("/tasks")
	public String getManageTasks() {
		return "manageTasks";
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
