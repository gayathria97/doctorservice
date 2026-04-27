package com.DoctorService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DoctorService.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{
	
	

}
