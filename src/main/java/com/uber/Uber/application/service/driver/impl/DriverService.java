package com.uber.Uber.application.service.driver.impl;

import com.uber.Uber.application.dto.DriverRequest;
import com.uber.Uber.application.dto.DriverResponse;
import com.uber.Uber.application.entity.Driver;
import com.uber.Uber.application.mapper.DriverMapper;
import com.uber.Uber.application.repository.DriverRepository;
import com.uber.Uber.application.service.driver.IDriver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverService implements IDriver {
    private final DriverRepository driverRepository;

    @Override
    @Transactional(readOnly = true)
    public Optional<DriverResponse> findById(Long id) {
        return driverRepository.findById(id)
                .map(driver -> DriverMapper.toDriverResponse((Driver) driver));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DriverResponse> findAll() {
        return driverRepository.findAll().stream()
                .map(driver -> DriverMapper.toDriverResponse((Driver) driver))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DriverResponse> findByEmail(String email) {
        return driverRepository.findByEmail(email)
                .map(driver -> DriverMapper.toDriverResponse((Driver) driver));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DriverResponse> findAvailableDrivers() {
        return driverRepository.findAll().stream()
                .filter(Driver::getIsAvailable)
                .map(driver -> DriverMapper.toDriverResponse((Driver) driver))
                .toList();
    }

    @Override
    public DriverResponse create(DriverRequest request) {
        if (driverRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Driver with email " + request.getEmail() + " already exists");
        }
        if (driverRepository.existsByLicenseNumber(request.getLicenseNumber())) {
            throw new IllegalArgumentException("Driver with license number " + request.getLicenseNumber() + " already exists");
        }

        Driver driver = DriverMapper.toDriverEntity(request);
        Driver savedDriver = driverRepository.save(driver);
        return DriverMapper.toDriverResponse(savedDriver);
    }

    @Override
    public DriverResponse update(Long id, DriverRequest request) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found with id: " + id));

        // Check if email is being changed and if new email already exists
        if (!driver.getEmail().equals(request.getEmail()) &&
                driverRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Driver with email " + request.getEmail() + " already exists");
        }

        // Check if license number is being changed and if new license already exists
        if (!driver.getLicenseNumber().equals(request.getLicenseNumber()) &&
                driverRepository.existsByLicenseNumber(request.getLicenseNumber())) {
            throw new IllegalArgumentException("Driver with license number " + request.getLicenseNumber() + " already exists");
        }

        DriverMapper.updateDriverEntity(driver, request);
        Driver updatedDriver = driverRepository.save(driver);
        return DriverMapper.toDriverResponse(updatedDriver);
    }

    @Override
    public void deleteById(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new IllegalArgumentException("Driver not found with id: " + id);
        }
        driverRepository.deleteById(id);
    }
}
