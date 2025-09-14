package com.wellcare.DoctorService.dto;

import com.wellcare.DoctorService.entity.Availability;
import com.wellcare.DoctorService.entity.Specialization;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorDto {
	private Long id;

	@NotBlank(message = "Name is required")
	private String name;

	@Email(message = "Email should be valid")
	@NotBlank(message = "Email is required")
	private String email;

	@Min(value = 25, message = "Age must be at least 25")
	private int age;

	@NotNull(message = "Specialization is required")
	private Specialization specialization;

	@Min(value = 0, message = "Experience cannot be negative")
	private int experience;

	@NotNull(message = "Availability status is required")
	private Availability availability;
}
