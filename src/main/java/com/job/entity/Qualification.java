package com.job.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity
public class Qualification {
	@Id
	private int qualificationId;
	private String education_Type;
	private String institution_Name;
	private int yearOfPassing;
	private String percentage;
	private boolean status;
	//Getter and Setter
	public String getEducation_Type() {
		return education_Type;
	}
	public void setEducation_Type(String education_Type) {
		this.education_Type = education_Type;
	}
	public String getInstitution_Name() {
		return institution_Name;
	}
	public void setInstitution_Name(String institution_Name) {
		this.institution_Name = institution_Name;
	}
	public int getYearOfPassing() {
		return yearOfPassing;
	}
	public void setYearOfPassing(int yearOfPassing) {
		this.yearOfPassing = yearOfPassing;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public Qualification(String education_Type, String institution_Name, int yearOfPassing, String percentage,
			boolean status) {
		super();
		this.education_Type = education_Type;
		this.institution_Name = institution_Name;
		this.yearOfPassing = yearOfPassing;
		this.percentage = percentage;
		this.status = status;
	}
	public Qualification() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
