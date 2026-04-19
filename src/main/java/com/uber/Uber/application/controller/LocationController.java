package com.uber.Uber.application.controller;

import com.uber.Uber.application.dto.ApiResponse;
import com.uber.Uber.application.dto.DriverLocation;
import com.uber.Uber.application.dto.NearbyDriversRequest;
import com.uber.Uber.application.service.location.ILocation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/location")
@RequiredArgsConstructor
public class LocationController {

    private final ILocation locationService;

    @PostMapping("/driverLocation")
    public ResponseEntity<ApiResponse<Boolean>> saveDriverLocation(@RequestBody DriverLocation driverLocation) {
        Boolean saved = locationService.saveDriverLocation(driverLocation.getDriverId(), driverLocation.getLatitude(), driverLocation.getLongitude());
        return ResponseEntity.ok(ApiResponse.success(saved));
    }

    @PostMapping("/nearbyDrivers")
    public ResponseEntity<ApiResponse<List<DriverLocation>>> getNearbyDrivers(@RequestBody NearbyDriversRequest request) {
        List<DriverLocation> nearbyDrivers = locationService.getNearbyDrivers(request.getLatitude(), request.getLongitude(), request.getRadius());
        return ResponseEntity.ok(ApiResponse.success(nearbyDrivers));
    }
}
