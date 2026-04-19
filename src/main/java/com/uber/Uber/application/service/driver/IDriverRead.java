package com.uber.Uber.application.service.driver;

import com.uber.Uber.application.dto.DriverResponse;

import java.util.List;
import java.util.Optional;

public interface IDriverRead {
    Optional<DriverResponse> findById(Long id);
    List<DriverResponse> findAll();
    Optional<DriverResponse> findByEmail(String email);
    List<DriverResponse> findAvailableDrivers();
}
