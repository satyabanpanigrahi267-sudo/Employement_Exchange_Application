package com.job.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.job.entity.JobPosting;
import com.job.service.JobPostingService;

@Controller
@RequestMapping("/")
public class JobPostingController {

    @Autowired
    private JobPostingService jobPostingService;

    // Template Views
    
    @GetMapping("/jobs")
    public String getAllJobs(Model model, 
                            @RequestParam(required = false) String title,
                            @RequestParam(required = false) String location) {
        List<JobPosting> jobs = jobPostingService.getAllJobPostings();
        
        // Simple filtering logic
        if (title != null && !title.isEmpty()) {
            jobs = jobs.stream()
                    .filter(j -> j.getTitle().toLowerCase().contains(title.toLowerCase()))
                    .toList();
        }
        
        if (location != null && !location.isEmpty()) {
            jobs = jobs.stream()
                    .filter(j -> j.getLocation().toLowerCase().contains(location.toLowerCase()))
                    .toList();
        }
        
        model.addAttribute("jobs", jobs);
        return "Applicant/jobs";
    }

    // REST API Endpoints
    
    @GetMapping("/api/job-postings")
    public List<JobPosting> getAllJobPostings() {
        return jobPostingService.getAllJobPostings();
    }

    @PostMapping("/api/job-postings")
    public JobPosting createJobPosting(@RequestBody JobPosting jobPosting) {
        return jobPostingService.saveJobPosting(jobPosting);
    }
}

