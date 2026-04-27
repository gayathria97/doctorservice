package com.DoctorService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.DoctorService.dto.DoctorDto;
import com.DoctorService.dto.DoctorPageResponse;
import com.DoctorService.dto.PatientDto;
import com.DoctorService.service.DoctorService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<DoctorDto> createDoctor(@RequestBody DoctorDto doctorDto) {
        DoctorDto savedDoctor = doctorService.createDoctor(doctorDto);
        return new ResponseEntity<>(savedDoctor, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable("id") Long doctorId) {
        DoctorDto doctorDto = doctorService.getDoctorById(doctorId);
        return ResponseEntity.ok(doctorDto);
    }

    // paginated get all
    @GetMapping
    public ResponseEntity<DoctorPageResponse> getAllDoctors(
            @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(value = "pageSize", defaultValue = "5", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
        DoctorPageResponse doctors = doctorService.getAllDoctors(pageNo, pageSize, sortBy, sortDir);
        return ResponseEntity.ok(doctors);
    }

    @PutMapping("{id}")
    public ResponseEntity<DoctorDto> updatedDoctor(
            @PathVariable("id") Long doctorId,
            @RequestBody DoctorDto updatedDoctor) {
        DoctorDto doctorDto = doctorService.updateDoctors(doctorId, updatedDoctor);
        return ResponseEntity.ok(doctorDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable("id") Long doctorId) {
        doctorService.deleteDoctor(doctorId);
        return ResponseEntity.ok("Doctor deleted successfully");
    }

    @GetMapping("/patient/{id}")
    public ResponseEntity<PatientDto> getPatientDetails(@PathVariable("id") Long patientId) {
        PatientDto patientDeatils = doctorService.getPatientDetailsByPatientId(patientId);
        return ResponseEntity.ok(patientDeatils);
    }
}