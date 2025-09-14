package com.wellcare.DoctorService.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wellcare.DoctorService.dto.DoctorDto;
import com.wellcare.DoctorService.entity.Availability;
import com.wellcare.DoctorService.entity.Specialization;
import com.wellcare.DoctorService.service.DoctorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

	private final DoctorService doctorService;

	// Create doctor
	@PostMapping
	public ResponseEntity<DoctorDto> createDoctor(@Valid @RequestBody DoctorDto doctorDto) {
		DoctorDto created = doctorService.createDoctor(doctorDto);
		return new ResponseEntity<>(created, HttpStatus.CREATED);
	}

	// Get doctor by ID
	@GetMapping("/{id}")
	public ResponseEntity<DoctorDto> getDoctorById(@PathVariable Long id) {
		DoctorDto doctor = doctorService.getDoctorById(id);
		return ResponseEntity.ok(doctor);
	}

	// Get all doctors
	@GetMapping
	public ResponseEntity<List<DoctorDto>> getAllDoctors() {
		List<DoctorDto> doctors = doctorService.getAllDoctors();
		return ResponseEntity.ok(doctors);
	}

	// Update doctor
	@PutMapping("/{id}")
	public ResponseEntity<DoctorDto> updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorDto doctorDto) {
		DoctorDto updated = doctorService.updateDoctor(id, doctorDto);
		return ResponseEntity.ok(updated);
	}

	// Get doctors by availability
	@GetMapping("/availability/{availability}")
	public ResponseEntity<List<DoctorDto>> getDoctorsByAvailability(@PathVariable Availability availability) {
		List<DoctorDto> doctors = doctorService.getDoctorsByAvailability(availability);
		return ResponseEntity.ok(doctors);
	}

	// Get doctors by specialization
	@GetMapping("/specialization/{specialization}")
	public ResponseEntity<List<DoctorDto>> getDoctorsBySpecialization(@PathVariable Specialization specialization) {
		List<DoctorDto> doctors = doctorService.getDoctorsBySpecialization(specialization);
		return ResponseEntity.ok(doctors);
	}

	// Delete doctor
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
		doctorService.deleteDoctor(id);
		return ResponseEntity.noContent().build();
	}
}
