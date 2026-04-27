package com.DoctorService.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctors")
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "first_name")
	private String firstName;
	
	@Column(name = "last_name")
	private String lastName;
	
	@Column(name = "specialization")
	private String specialization;
	
	@Column(name = "ph_number")
	private String phone;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "qualification")
	private String qualification;
	
	@Column(name = "experience_years")
	private Integer experienceYears;
	
	@Column(name = "license_number")
	private String licenseNumber;
	
	@Column(name = "consultation_fee")
	private BigDecimal consultationFee;
	
	@Column(name = "status")
	private String active;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	
	
	@Column(name = "patient_id")       //
	private Long patientId;
	
	

	public Doctor(Long id, String firstName, String lastName, String specialization, String phone, String email,
			String qualification, Integer experienceYears, String licenseNumber, BigDecimal consultationFee,
			String active, LocalDateTime createdAt, LocalDateTime updatedAt, Long patientId) {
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
		this.patientId = patientId;  //
	}



	public Doctor() {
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



	public Long getPatientId() {       //
		return patientId;
	}



	public void setPatientId(Long patientId) {     //
		this.patientId = patientId;
	}
	
	

}
