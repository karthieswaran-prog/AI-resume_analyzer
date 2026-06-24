package com.resumeanalyzer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resumeanalyzer.model.UserApplication;

public interface UserApplicationRepository
        extends JpaRepository<UserApplication, Long> {
}