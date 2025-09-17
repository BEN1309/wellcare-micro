package com.wellcare.UserService.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.wellcare.UserService.event.DoctorRegisteredEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorRegistrationProducer {
	
	private static final String TOPIC = "doctor-registered";
	
	private final KafkaTemplate<String, DoctorRegisteredEvent> kafkaTemplate;
	
	public void sendDoctorRegisteredEvent(DoctorRegisteredEvent event) {
		kafkaTemplate.send(TOPIC, event);
		System.out.println(" DoctorRegisteredEvent sent to Kafka: "+event);
	}
}
