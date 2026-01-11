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

import com.application.management.entity.Task;
import com.application.management.service.TaskService;

@Controller
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @GetMapping("/tasks")
    public String getManageTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("newTask", new Task());
        return "manageTasks";
    }
    
    @PostMapping("/createTask")
    public String createTask(
            @ModelAttribute("newTask") Task task,
            RedirectAttributes redirectAttributes) {
        
        taskService.saveTask(task);
        redirectAttributes.addFlashAttribute("successMessage", "Task created successfully!");
        return "redirect:/tasks";
    }
    
    @GetMapping("/task/{id}")
    @ResponseBody
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }
    
    @PostMapping("/updateTask")
    public String updateTask(
            @ModelAttribute("newTask") Task task,
            RedirectAttributes redirectAttributes) {
        
        taskService.saveTask(task);
        redirectAttributes.addFlashAttribute("successMessage", "Task updated successfully!");
        return "redirect:/tasks";
    }
    
    @GetMapping("/deleteTask/{id}")
    public String deleteTask(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        
        taskService.deleteTask(id);
        redirectAttributes.addFlashAttribute("successMessage", "Task deleted successfully!");
        return "redirect:/tasks";
    }
}
