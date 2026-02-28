package com.example.yourtrustedvehicleservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.yourtrustedvehicleservice.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}

