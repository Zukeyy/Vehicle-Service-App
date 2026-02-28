package com.example.yourtrustedvehicleservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.yourtrustedvehicleservice.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}
