package com.codewithvicky.garageManagement.repository;

import com.codewithvicky.garageManagement.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Custom method to find a customer by phone number
    Optional<Customer> findByPhoneNumber(String phoneNumber);
}
