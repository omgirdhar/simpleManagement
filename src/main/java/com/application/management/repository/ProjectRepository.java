package com.application.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.application.management.entity.Projects;

public interface ProjectRepository extends JpaRepository<Projects, Long> {
}