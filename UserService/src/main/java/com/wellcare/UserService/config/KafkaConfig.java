package com.wellcare.UserService.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
	
	@Bean
	NewTopic doctorRegisteredTopic() {
		return TopicBuilder.name("doctor-registered")
				.partitions(3) // can adjust
				.replicas(1)	//for local dev kept 1 
				.build();
	}
}
