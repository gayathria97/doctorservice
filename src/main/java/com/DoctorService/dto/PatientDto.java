package com.DoctorService.dto;

import java.util.Date;

public class PatientDto {
	
	private Long id;
	private String firstName;
	private String lastName;
	private Date dateofBirth;
	private int age;
	private String gender;
	private String email;
	private int phnumber;
	private String address;
	private String medhistory;
	private Long insuranceid;
	
	
	public PatientDto(Long id, String firstName, String lastName, Date dateofBirth, int age, String gender,
			String email, int phnumber, String address, String medhistory, Long insuranceid) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.dateofBirth = dateofBirth;
		this.age = age;
		this.gender = gender;
		this.email = email;
		this.phnumber = phnumber;
		this.address = address;
		this.medhistory = medhistory;
		this.insuranceid = insuranceid;
	}


	public PatientDto() {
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


	public Date getDateofBirth() {
		return dateofBirth;
	}


	public void setDateofBirth(Date dateofBirth) {
		this.dateofBirth = dateofBirth;
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public int getPhnumber() {
		return phnumber;
	}


	public void setPhnumber(int phnumber) {
		this.phnumber = phnumber;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getMedhistory() {
		return medhistory;
	}


	public void setMedhistory(String medhistory) {
		this.medhistory = medhistory;
	}


	public Long getInsuranceid() {
		return insuranceid;
	}


	public void setInsuranceid(Long insuranceid) {
		this.insuranceid = insuranceid;
	}

}
