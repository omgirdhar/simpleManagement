package com.application.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.application.management.entity.Projects;
import com.application.management.service.ProjectService;



@Controller
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    /* SHOW PAGE */
    @GetMapping("/projects")
    public String getManageProjects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("newProject", new Projects());
        return "manageProjects";
    }

    /* CREATE */
    @PostMapping("/createProject")
    public String createProject(
            @ModelAttribute("newProject") Projects project,
            RedirectAttributes redirectAttributes) {

        projectService.saveProject(project);
        redirectAttributes.addFlashAttribute(
                "successMessage", "Project created successfully!");

        return "redirect:/projects";
    }

    /* GET SINGLE PROJECT FOR AJAX */
    @GetMapping("/project/{id}")
    @ResponseBody
    public ResponseEntity<Projects> getProject(@PathVariable Long id) {
        Projects project = projectService.getProjectById(id);
        return ResponseEntity.ok(project);
    }
    
    /* UPDATE */
    @PostMapping("/updateProject")
    public String updateProject(
            @ModelAttribute("newProject") Projects project,
            RedirectAttributes redirectAttributes) {

        projectService.saveProject(project);
        redirectAttributes.addFlashAttribute(
                "successMessage", "Project updated successfully!");

        return "redirect:/projects";
    }

    /* DELETE */
    @GetMapping("/deleteProject/{id}")
    public String deleteProject(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        projectService.deleteProject(id);
        redirectAttributes.addFlashAttribute(
                "successMessage", "Project deleted successfully!");

        return "redirect:/projects";
    }
}
