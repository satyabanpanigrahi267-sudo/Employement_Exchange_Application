package com.job.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.job.entity.Employer;
import com.job.repository.EmployerRepository;

@Service
public class EmployerService {

    private final EmployerRepository employerRepository;


    public EmployerService(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }

    public Employer getEmployerById(Long id) {
        return employerRepository.findById(id).orElse(null);
    }

    public Employer saveEmployer(Employer employer) {
        return employerRepository.save(employer);
    }

    public void deleteEmployer(Long id) {
        employerRepository.deleteById(id);
    }
}
