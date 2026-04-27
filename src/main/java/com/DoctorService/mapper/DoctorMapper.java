package com.DoctorService.mapper;

import com.DoctorService.dto.DoctorDto;
import com.DoctorService.entity.Doctor;

public class DoctorMapper {
	
		public static DoctorDto mapToDoctorDto(Doctor doctor) {
			return new DoctorDto(
					doctor.getId(),
					doctor.getFirstName(),
					doctor.getLastName(),
					doctor.getSpecialization(),
					doctor.getPhone(),
					doctor.getEmail(),
					doctor.getQualification(),
					doctor.getExperienceYears(),
					doctor.getLicenseNumber(),
					doctor.getConsultationFee(),
					doctor.getActive(),
					doctor.getCreatedAt(),
					doctor.getUpdatedAt(),
					doctor.getPatientId()
					);
		}
		
		public static Doctor mapToDoctor(DoctorDto doctorDto) {
			return new Doctor(
					doctorDto.getId(),
					doctorDto.getFirstName(),
					doctorDto.getLastName(),
					doctorDto.getSpecialization(),
					doctorDto.getPhone(),
					doctorDto.getEmail(),
					doctorDto.getQualification(),
					doctorDto.getExperienceYears(),
					doctorDto.getLicenseNumber(),
					doctorDto.getConsultationFee(),
					doctorDto.getActive(),
					doctorDto.getCreatedAt(),
					doctorDto.getUpdatedAt(), 
					doctorDto.getPatientId()
					);
		}

}
