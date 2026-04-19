package com.uber.Uber.application.mapper;

import com.uber.Uber.application.dto.DriverRequest;
import com.uber.Uber.application.dto.DriverResponse;
import com.uber.Uber.application.entity.Driver;

public class DriverMapper {
    public static Driver toDriverEntity(DriverRequest request){
        return Driver.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .licenseNumber(request.getLicenseNumber())
                .vehicleModel(request.getVehicleModel())
                .vehiclePlateNumber(request.getVehiclePlateNumber())
                .isAvailable(true) // New drivers are available by default
                .build();
    }

    public static DriverResponse toDriverResponse(Driver entity){
        return DriverResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .licenseNumber(entity.getLicenseNumber())
                .vehicleModel(entity.getVehicleModel())
                .vehiclePlateNumber(entity.getVehiclePlateNumber())
                .isAvailable(entity.getIsAvailable())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static void updateDriverEntity(Driver driver, DriverRequest request) {
        driver.setName(request.getName());
        driver.setEmail(request.getEmail());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setVehicleModel(request.getVehicleModel());
        driver.setVehiclePlateNumber(request.getVehiclePlateNumber());
        // Availability is not updated here, it should be handled separately
    }
}
