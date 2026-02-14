package com.job.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.entity.JobPosting;
import com.job.repository.JobPostingRepository;

@Service
public class JobPostingService {

    @Autowired
    private JobPostingRepository jobPostingRepository;

    public List<JobPosting> getAllJobPostings() {
        return jobPostingRepository.findAll();
    }

    public JobPosting saveJobPosting(JobPosting jobPosting) {
        return jobPostingRepository.save(jobPosting);
    }
    
    public JobPosting getJobPostingById(Long id) {
        Optional<JobPosting> job = jobPostingRepository.findById(id);
        return job.orElse(null);
    }
    
    public void deleteJobPosting(Long id) {
        jobPostingRepository.deleteById(id);
    }
}

