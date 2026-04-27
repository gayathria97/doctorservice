package com.DoctorService.service;


import com.DoctorService.dto.DoctorDto;
import com.DoctorService.dto.DoctorPageResponse;
import com.DoctorService.dto.PatientDto;

public interface DoctorService {
	


    DoctorDto createDoctor(DoctorDto doctorDto);

    DoctorDto getDoctorById(Long doctorId);

    DoctorPageResponse getAllDoctors(int pageNo, int pageSize, String sortBy, String sortDir);

    DoctorDto updateDoctors(Long doctorId, DoctorDto updatedDoctor);

    void deleteDoctor(Long doctorId);

    PatientDto getPatientDetailsByPatientId(Long patientId);
	

}
