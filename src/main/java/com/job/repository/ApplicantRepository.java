package com.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.entity.Applicant;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
    // Additional custom queries can be added here
}
