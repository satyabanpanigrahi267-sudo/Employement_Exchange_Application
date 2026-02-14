package com.job.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.job.entity.Employer;
import com.job.entity.JobPosting;
import com.job.service.EmployerService;
import com.job.service.JobPostingService;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    @Autowired
    private EmployerService employerService;
    
    @Autowired
    private JobPostingService jobPostingService;

    // Template Views
    
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("employer", new Employer());
        return "Employer/register";
    }

    @PostMapping("/register")
    public String registerEmployer(Employer employer, Model model) {
        try {
            employerService.saveEmployer(employer);
            model.addAttribute("success", "Registration successful! Please login.");
            return "redirect:/employer/login";
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            return "Employer/register";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "Employer/login";
    }

    @PostMapping("/login")
    public String loginEmployer(String email, String password, Model model) {
        // Add authentication logic here
        model.addAttribute("success", "Login successful!");
        return "redirect:/employer/dashboard";
    }

    @GetMapping("/post-job")
    public String postJobForm(Model model) {
        model.addAttribute("jobPosting", new JobPosting());
        return "Employer/post_job";
    }

    @PostMapping("/post-job")
    public String postJob(JobPosting jobPosting, Model model) {
        try {
            jobPostingService.saveJobPosting(jobPosting);
            model.addAttribute("success", "Job posted successfully!");
            return "redirect:/employer/dashboard";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to post job: " + e.getMessage());
            return "Employer/post_job";
        }
    }

    @GetMapping("/dashboard")
    public String employerDashboard(Model model) {
        List<JobPosting> jobs = jobPostingService.getAllJobPostings();
        model.addAttribute("jobs", jobs);
        return "Employer/dashboard";
    }

    // REST API Endpoints (keeping for backward compatibility)
    
    @GetMapping("/api/all")
    public List<Employer> getAllEmployers() {
        return employerService.getAllEmployers();
    }

    @GetMapping("/api/{id}")
    public Employer getEmployerById(@PathVariable Long id) {
        return employerService.getEmployerById(id);
    }

    @PostMapping("/api/save")
    public Employer saveEmployer(@RequestBody Employer employer) {
        return employerService.saveEmployer(employer);
    }

    @DeleteMapping("/api/{id}")
    public void deleteEmployer(@PathVariable Long id) {
        employerService.deleteEmployer(id);
    }
}
