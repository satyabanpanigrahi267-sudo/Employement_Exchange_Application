package com.job.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.job.entity.Applicant;
import com.job.entity.JobPosting;
import com.job.service.ApplicantService;
import com.job.service.JobPostingService;

@Controller
@RequestMapping("/applicant")
public class ApplicantController {

    @Autowired
    private ApplicantService applicantService;
    
    @Autowired
    private JobPostingService jobPostingService;

    // Template Views
    
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("applicant", new Applicant());
        return "Applicant/register";
    }

    @PostMapping("/register")
    public String registerApplicant(Applicant applicant, Model model) {
        try {
            applicantService.saveApplicant(applicant);
            model.addAttribute("success", "Registration successful! Please login.");
            return "redirect:/applicant/login";
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            return "Applicant/register";
        }
    }

    @GetMapping("/login")
    public String loginForm() {
        return "Applicant/login";
    }

    @PostMapping("/login")
    public String loginApplicant(String email, String password, Model model) {
        // Add authentication logic here
        model.addAttribute("success", "Login successful!");
        return "redirect:/jobs";
    }

    @GetMapping("/apply/{id}")
    public String applyForJob(@PathVariable Long id, Model model) {
        JobPosting job = jobPostingService.getJobPostingById(id);
        model.addAttribute("job", job);
        return "Applicant/apply";
    }

    @PostMapping("/submit-application/{id}")
    public String submitApplication(@PathVariable Long id, String applicantName, 
                                   String applicantEmail, String applicantPhone,
                                   String coverLetter, Model model) {
        try {
            // Create new applicant from form data
            Applicant applicant = new Applicant();
            applicant.setName(applicantName);
            applicant.setEmail(applicantEmail);
            applicant.setMobile(Long.parseLong(applicantPhone));
            applicant.setJobId(id);
            
            applicantService.saveApplicant(applicant);
            model.addAttribute("success", "Application submitted successfully!");
            return "redirect:/jobs";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to submit application: " + e.getMessage());
            return "Applicant/apply";
        }
    }

    // REST API Endpoints (keeping for backward compatibility)
    
    @GetMapping("/api/all")
    public List<Applicant> getAllApplicants() {
        return applicantService.getAllApplicants();
    }

    @GetMapping("/api/{id}")
    public Applicant getApplicantById(@PathVariable Long id) {
        return applicantService.getApplicantById(id);
    }

    @PostMapping("/api/save")
    public Applicant saveApplicant(@RequestBody Applicant applicant) {
        return applicantService.saveApplicant(applicant);
    }

    @PutMapping("/api/{id}")
    public Applicant updateApplicant(@PathVariable Long id, @RequestBody Applicant applicant) {
        return applicantService.updateApplicant(id, applicant);
    }

    @DeleteMapping("/api/{id}")
    public void deleteApplicant(@PathVariable Long id) {
        applicantService.deleteApplicant(id);
    }
}

