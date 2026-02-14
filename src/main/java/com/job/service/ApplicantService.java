package com.job.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.entity.Applicant;
import com.job.repository.ApplicantRepository;

@Service
public class ApplicantService {

    @Autowired
    private ApplicantRepository applicantRepository;

    public List<Applicant> getAllApplicants() {
        return applicantRepository.findAll();
    }

    public Applicant saveApplicant(Applicant applicant) {
        return applicantRepository.save(applicant);
    }

	public Applicant getApplicantById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	public Applicant updateApplicant(Long id, Applicant applicant) {
		// TODO Auto-generated method stub
		return null;
	}

	public void deleteApplicant(Long id) {
		// TODO Auto-generated method stub
		
	}

    // Additional service methods can be added here
}

