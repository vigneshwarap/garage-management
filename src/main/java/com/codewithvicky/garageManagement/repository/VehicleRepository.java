package com.codewithvicky.garageManagement.repository;

import com.codewithvicky.garageManagement.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // Custom queries can be added here if needed
    Vehicle findByRegistrationNumber(String registrationNumber);
}
