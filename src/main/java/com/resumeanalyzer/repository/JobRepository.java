package com.resumeanalyzer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.resumeanalyzer.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("SELECT DISTINCT j.jobTitle FROM Job j ORDER BY j.jobTitle ASC")
    List<String> findDistinctJobTitles();
    List<Job> findByJobTitleIgnoreCase(String jobTitle);
}