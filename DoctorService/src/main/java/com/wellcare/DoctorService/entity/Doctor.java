package com.wellcare.DoctorService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "doctors")
@Builder
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long userId;
	private String username;
	
	@Column(nullable = false)
	private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private int age;
    
    @Enumerated(EnumType.STRING)
    private Specialization specialization;
    
    @Column(name = "expYears")
    private int experience;

    @Enumerated(EnumType.STRING)
    private Availability availability;
	
}
