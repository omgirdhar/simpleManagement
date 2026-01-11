package com.application.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.application.management.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
