package com.job.entity;


import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    private String title;
    private String description;
    private String requirements;
    private double salary;
    private String location;
    private Date expiryDate;
    
    // Getters and Setters
	public Long getJobId() {
		return jobId;
	}
	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRequirements() {
		return requirements;
	}
	public void setRequirements(String requirements) {
		this.requirements = requirements;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	 // Constructors
	public JobPosting(Long jobId, String title, String description, String requirements, double salary, String location,
			Date expiryDate) {
		super();
		this.jobId = jobId;
		this.title = title;
		this.description = description;
		this.requirements = requirements;
		this.salary = salary;
		this.location = location;
		this.expiryDate = expiryDate;
	}
	public JobPosting() {
		super();
		// TODO Auto-generated constructor stub
	}

   
	
}
