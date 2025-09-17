package com.wellcare.DoctorService.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.wellcare.DoctorService.entity.Doctor;
import com.wellcare.DoctorService.event.DoctorRegisteredEvent;
import com.wellcare.DoctorService.repository.DoctorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorRegistrationConsumer {
	
	private final DoctorRepository doctorRepository;
	
	@KafkaListener(topics = "doctor-registered", groupId = "doctor-service-group" )
	public void consume(DoctorRegisteredEvent event) {
        System.out.println("DoctorRegisteredEvent consumed in DoctorService: " + event);

        Doctor doctor = new Doctor();
        doctor.setUserId(event.getUserId());
        doctor.setName(event.getName());
        doctor.setEmail(event.getEmail());
        doctor.setUsername(event.getUsername());

        doctorRepository.save(doctor);
        System.out.println("Doctor saved in DoctorService DB: " + doctor);
    }
	
}
