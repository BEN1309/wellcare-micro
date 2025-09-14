package com.wellcare.DoctorService.service;

import java.util.List;

import com.wellcare.DoctorService.dto.DoctorDto;
import com.wellcare.DoctorService.entity.Availability;
import com.wellcare.DoctorService.entity.Specialization;

public interface DoctorService {
	DoctorDto createDoctor(DoctorDto doctorDto);

	DoctorDto getDoctorById(Long id);

	List<DoctorDto> getAllDoctors();

	DoctorDto updateDoctor(Long id, DoctorDto doctorDto);

	void deleteDoctor(Long id);

	List<DoctorDto> getDoctorsByAvailability(Availability availability);

	List<DoctorDto> getDoctorsBySpecialization(Specialization specialization);
}
