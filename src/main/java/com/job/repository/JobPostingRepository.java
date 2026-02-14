package com.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.entity.JobPosting;

public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {
    // Additional custom queries can be added here
}
