package com.DoctorService.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.DoctorService.dto.PatientDto;


@FeignClient(name = "patientservice", 
//url = "http://localhost:8086"
url = "http://a5da14b1e014c498e959df923143d34e-26867679.us-east-1.elb.amazonaws.com")
public interface PatientClient {
	
	@GetMapping("/api/patients/{id}")
	PatientDto getPatientById(@PathVariable("id") Long id);

}
