package com.DoctorService.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DoctorDto {
	
	private Long id;
	private String firstName;
	private String lastName;
	private String specialization;
	private String phone;
	private String email;
	private String qualification;
	private Integer experienceYears;
	private String licenseNumber;
	private BigDecimal consultationFee;
	private String active;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Long patientId;
	
	
	public DoctorDto(Long id, String firstName, String lastName, String specialization, String phone, String email,
			String qualification, Integer experienceYears, String licenseNumber, BigDecimal consultationFee, 
			String active, LocalDateTime createdAt, LocalDateTime updatedAt,Long patientId) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.specialization = specialization;
		this.phone = phone;
		this.email = email;
		this.qualification = qualification;
		this.experienceYears = experienceYears;
		this.licenseNumber = licenseNumber;
		this.consultationFee = consultationFee;
		this.active = active;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.patientId = patientId;
	}


	public DoctorDto() {
		super();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public String getSpecialization() {
		return specialization;
	}


	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getQualification() {
		return qualification;
	}


	public void setQualification(String qualification) {
		this.qualification = qualification;
	}


	public Integer getExperienceYears() {
		return experienceYears;
	}


	public void setExperienceYears(Integer experienceYears) {
		this.experienceYears = experienceYears;
	}


	public String getLicenseNumber() {
		return licenseNumber;
	}


	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}


	public BigDecimal getConsultationFee() {
		return consultationFee;
	}
	

	public void setConsultationFee(BigDecimal consultationFee) {
		this.consultationFee = consultationFee;
	}
	
	
	public String getActive() {
		return active;
	}


	public void setActive(String active) {
		this.active = active;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}


	public Long getPatientId() {
		return patientId;
	}


	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}
	
	
	
}
