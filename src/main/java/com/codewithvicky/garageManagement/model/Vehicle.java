package com.codewithvicky.garageManagement.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vehicle_seq")
    @SequenceGenerator(name = "vehicle_seq", sequenceName = "vehicle_seq", allocationSize = 1)
    private Long id;

    @Column(name = "registration_number", unique = true, nullable = false)
    private String registrationNumber;

    @Column(name = "last_odo")
    private Integer lastOdo;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "last_service_date")
    private LocalDate lastServiceDate;

    @Column(name = "created_at", updatable = false)
    private LocalDate createdAt;

    @Column(name = "updated_at")
    private LocalDate updatedAt;

    public Vehicle() {
    }

    public Vehicle(String registrationNumber, Integer lastOdo, String vehicleType, LocalDate lastServiceDate) {
        this.registrationNumber = registrationNumber;
        this.lastOdo = lastOdo;
        this.vehicleType = vehicleType;
        this.lastServiceDate = lastServiceDate;
    }

    @PrePersist
    public void onCreate() {
        // Set the createdAt and updatedAt before persisting the entity
        this.createdAt = LocalDate.now();  // or use LocalDateTime.now() if you want time as well
        this.updatedAt = LocalDate.now();
    }

    @PreUpdate
    public void onUpdate() {
        // Set updatedAt whenever the entity is updated
        this.updatedAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public Integer getLastOdo() {
        return lastOdo;
    }

    public void setLastOdo(Integer lastOdo) {
        this.lastOdo = lastOdo;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public LocalDate getLastServiceDate() {
        return lastServiceDate;
    }

    public void setLastServiceDate(LocalDate lastServiceDate) {
        this.lastServiceDate = lastServiceDate;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }
}
