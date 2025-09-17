package com.wellcare.UserService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wellcare.UserService.event.DoctorRegisteredEvent;
import com.wellcare.UserService.kafka.DoctorRegistrationProducer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/doctors")
@RequiredArgsConstructor
public class DoctorRegistrationController {
	
	private final DoctorRegistrationProducer producer;

    // Endpoint to send DoctorRegisteredEvent to Kafka
    @PostMapping("/register-event")
    public ResponseEntity<String> registerDoctorEvent(@RequestBody DoctorRegisteredEvent event) {
        producer.sendDoctorRegisteredEvent(event);
        return ResponseEntity.ok("DoctorRegisteredEvent sent to Kafka!");
    }
}
