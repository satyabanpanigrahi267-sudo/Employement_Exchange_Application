package com.job.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Applicant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicantId;

    private Long jobId; // Foreign key referencing JobPosting
    private String name;
    private Date DOB;
    private String email;
    private Long mobile;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "addressId")
    private Address address;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "applicant_id")
    private List<Qualification> qualifications;
    
    // Getters and Setters
    
	public Long getApplicantId() {
		return applicantId;
	}
	
	public List<Qualification> getQualifications() {
		return qualifications;
	}

	public void setQualifications(List<Qualification> qualifications) {
		this.qualifications = qualifications;
	}

	public void setApplicantId(Long applicantId) {
		this.applicantId = applicantId;
	}
	public Long getJobId() {
		return jobId;
	}
	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Date getDOB() {
		return DOB;
	}
	public void setDOB(Date dOB) {
		DOB = dOB;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getMobile() {
		return mobile;
	}
	public void setMobile(Long mobile) {
		this.mobile = mobile;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}

 
    // Constructors
	
	

	public Applicant() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Applicant(Long applicantId, Long jobId, String name, Date dOB, String email, Long mobile, Address address,
			List<Qualification> qualifications) {
		super();
		this.applicantId = applicantId;
		this.jobId = jobId;
		this.name = name;
		DOB = dOB;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
		this.qualifications = qualifications;
	}


	
}

