package com.DoctorService.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.DoctorService.dto.DoctorDto;
import com.DoctorService.dto.DoctorPageResponse;
import com.DoctorService.dto.PatientDto;
import com.DoctorService.entity.Doctor;
import com.DoctorService.exception.ResourceNotFoundException;
import com.DoctorService.mapper.DoctorMapper;
import com.DoctorService.repository.DoctorRepository;
import com.DoctorService.service.DoctorService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private com.DoctorService.client.PatientClient PatientClient;

    @Override
    public DoctorDto createDoctor(DoctorDto doctorDto) {
        Doctor doctor = DoctorMapper.mapToDoctor(doctorDto);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.mapToDoctorDto(savedDoctor);
    }

    @Override
    public DoctorDto getDoctorById(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor isn't exists with given id:" + doctorId));
        return DoctorMapper.mapToDoctorDto(doctor);
    }

    @Override
    public DoctorPageResponse getAllDoctors(int pageNo, int pageSize, String sortBy, String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Doctor> doctorsPage = doctorRepository.findAll(pageable);

        List<DoctorDto> content = doctorsPage.getContent()
                .stream()
                .map(DoctorMapper::mapToDoctorDto)
                .collect(Collectors.toList());

        return new DoctorPageResponse(
                content,
                doctorsPage.getNumber(),
                doctorsPage.getSize(),
                doctorsPage.getTotalElements(),
                doctorsPage.getTotalPages(),
                doctorsPage.isLast()
        );
    }

    @Override
    public DoctorDto updateDoctors(Long doctorId, DoctorDto updatedDoctor) {

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
                () -> new ResourceNotFoundException("Doctor isn't exists with given id:" + doctorId)
        );

        doctor.setFirstName(updatedDoctor.getFirstName());
        doctor.setLastName(updatedDoctor.getLastName());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        doctor.setPhone(updatedDoctor.getPhone());
        doctor.setEmail(updatedDoctor.getEmail());
        doctor.setQualification(updatedDoctor.getQualification());
        doctor.setExperienceYears(updatedDoctor.getExperienceYears());
        doctor.setLicenseNumber(updatedDoctor.getLicenseNumber());
        doctor.setConsultationFee(updatedDoctor.getConsultationFee());
        doctor.setActive(updatedDoctor.getActive());
        doctor.setCreatedAt(updatedDoctor.getCreatedAt());
        doctor.setUpdatedAt(updatedDoctor.getUpdatedAt());

        Doctor updatedDoctorObj = doctorRepository.save(doctor);

        return DoctorMapper.mapToDoctorDto(updatedDoctorObj);
    }

    @Override
    public void deleteDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
                () -> new ResourceNotFoundException("Doctor isn't exists with given id:" + doctorId)
        );
        doctorRepository.deleteById(doctorId);
    }

    @Override
    @CircuitBreaker(name = "patientService", fallbackMethod = "fallbackPatient")
    public PatientDto getPatientDetailsByPatientId(Long patientId) {
        return PatientClient.getPatientById(patientId);
    }

    public PatientDto fallbackPatient(Long id, Throwable ex) {
        PatientDto patient = new PatientDto();
        patient.setId(id);
        patient.setFirstName("Patient service Unavailable");
        return patient;
    }
}