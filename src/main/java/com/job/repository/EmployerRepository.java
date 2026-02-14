package com.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.job.entity.Employer;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, Long> {
    // You can add custom queries if needed
}

