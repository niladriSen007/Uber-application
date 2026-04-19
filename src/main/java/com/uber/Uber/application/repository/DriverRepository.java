package com.uber.Uber.application.repository;

import com.uber.Uber.application.entity.Driver;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver,Long> {
    Optional<Object> findByEmail(String email);

    boolean existsByEmail(@NotBlank(message = "Email is required") @Email(message = "Email should be valid") String email);

    boolean existsByLicenseNumber(@NotBlank(message = "License number is required") String licenseNumber);
}
