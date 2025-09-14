package com.wellcare.DoctorService.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.wellcare.DoctorService.dto.DoctorDto;
import com.wellcare.DoctorService.entity.Availability;
import com.wellcare.DoctorService.entity.Doctor;
import com.wellcare.DoctorService.entity.Specialization;
import com.wellcare.DoctorService.exception.ResourceNotFoundException;
import com.wellcare.DoctorService.repository.DoctorRepository;
import com.wellcare.DoctorService.service.DoctorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
	
	private final DoctorRepository doctorRepository;	
	
	// Helper methods to map between DTO and Entity
    private DoctorDto mapToDto(Doctor doctor) {
        return DoctorDto.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .email(doctor.getEmail())
                .age(doctor.getAge())
                .specialization(doctor.getSpecialization())
                .experience(doctor.getExperience())
                .availability(doctor.getAvailability())
                .build();
    }

    private Doctor mapToEntity(DoctorDto dto) {
        return Doctor.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .age(dto.getAge())
                .specialization(dto.getSpecialization())
                .experience(dto.getExperience())
                .availability(dto.getAvailability())
                .build();
    }
	
	

	@Override
	public DoctorDto createDoctor(DoctorDto doctorDto) {
		Doctor doctor = mapToEntity(doctorDto);
        Doctor saved = doctorRepository.save(doctor);
        return mapToDto(saved);
	}

	@Override
	public DoctorDto getDoctorById(Long id) {
		Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return mapToDto(doctor);
	}

	@Override
	public List<DoctorDto> getAllDoctors() {
		return doctorRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
	}

	@Override
	public DoctorDto updateDoctor(Long id, DoctorDto doctorDto) {
		 Doctor doctor = doctorRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
	        doctor.setName(doctorDto.getName());
	        doctor.setEmail(doctorDto.getEmail());
	        doctor.setAge(doctorDto.getAge());
	        doctor.setSpecialization(doctorDto.getSpecialization());
	        doctor.setExperience(doctorDto.getExperience());
	        doctor.setAvailability(doctorDto.getAvailability());
	        Doctor updated = doctorRepository.save(doctor);
	        return mapToDto(updated);
	}

	@Override
	public void deleteDoctor(Long id) {
		 Doctor doctor = doctorRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
	        doctorRepository.delete(doctor);

	}

	@Override
	public List<DoctorDto> getDoctorsByAvailability(Availability availability) {
		return doctorRepository.findByAvailability(availability)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
	}

	@Override
	public List<DoctorDto> getDoctorsBySpecialization(Specialization specialization) {
		return doctorRepository.findBySpecialization(specialization)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
	}

}
