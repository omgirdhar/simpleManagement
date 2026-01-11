package com.application.management.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tasks")
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long userId;
    private Long projectId;    
    private Long taskTypeId;    
    private Long taskStatusId;    
    @Column(nullable = false)
    private String title;
    
    private String description;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdOn = new Date();
    
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;
    
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;
    
    @Column(unique = true)
    private String taskNo;
    
    // Default constructor
    public Task() {}
    
    // Constructor
    public Task(Long userId, Long projectId, Long taskTypeId, Long taskStatusId, 
                String title, String description, Date startDate, Date dueDate, String taskNo) {
        this.userId = userId;
        this.projectId = projectId;
        this.taskTypeId = taskTypeId;
        this.taskStatusId = taskStatusId;
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.taskNo = taskNo;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    
    public Long getTaskTypeId() { return taskTypeId; }
    public void setTaskTypeId(Long taskTypeId) { this.taskTypeId = taskTypeId; }
    
    public Long getTaskStatusId() { return taskStatusId; }
    public void setTaskStatusId(Long taskStatusId) { this.taskStatusId = taskStatusId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Date getCreatedOn() { return createdOn; }
    public void setCreatedOn(Date createdOn) { this.createdOn = createdOn; }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    
    public String getTaskNo() { return taskNo; }
    public void setTaskNo(String taskNo) { this.taskNo = taskNo; }
}
