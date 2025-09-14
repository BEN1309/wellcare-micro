package com.wellcare.DoctorService.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.wellcare.DoctorService.entity.Availability;
import com.wellcare.DoctorService.entity.Doctor;
import com.wellcare.DoctorService.entity.Specialization;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
		
	// Find doctors by availability
    List<Doctor> findByAvailability(Availability availability);

    // Find doctor by email
    Optional<Doctor> findByEmail(String email);

    // Find doctors by specialization
    List<Doctor> findBySpecialization(Specialization specialization);

    // Custom query example (count doctors with specific availability)
    @Query("SELECT COUNT(d) FROM Doctor d WHERE d.availability = ?1")
    long countByAvailability(Availability availability);
	
}
