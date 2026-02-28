package com.example.yourtrustedvehicleservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.yourtrustedvehicleservice.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
