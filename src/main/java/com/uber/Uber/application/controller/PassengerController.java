package com.uber.Uber.application.controller;

import com.uber.Uber.application.dto.ApiResponse;
import com.uber.Uber.application.dto.PassengerRequest;
import com.uber.Uber.application.dto.PassengerResponse;
import com.uber.Uber.application.service.passenger.IPassenger;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
public class PassengerController {

    private final IPassenger  passengerService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PassengerResponse>>> getAllPassengers() {
        List<PassengerResponse> passengers = passengerService.findAll();
        return ResponseEntity.ok(ApiResponse.success(passengers));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PassengerResponse>> getPassengerById(@PathVariable Long id) {
        return passengerService.findById(id)
                .map(passenger -> ResponseEntity.ok(ApiResponse.success(passenger)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Passenger not found with id: " + id, 404)));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<PassengerResponse>> getPassengerByEmail(@PathVariable String email) {
        return passengerService.findByEmail(email)
                .map(passenger -> ResponseEntity.ok(ApiResponse.success(passenger)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Passenger not found with email: " + email, 404)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PassengerResponse>> createPassenger(@Valid @RequestBody PassengerRequest request) {
        try {
            PassengerResponse passenger = passengerService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success(passenger, 201));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage(), 400));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PassengerResponse>> updatePassenger(
            @PathVariable Long id,
            @Valid @RequestBody PassengerRequest request) {
        try {
            PassengerResponse passenger = passengerService.update(id, request);
            return ResponseEntity.ok(ApiResponse.success(passenger));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage(), 400));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePassenger(@PathVariable Long id) {
        try {
            passengerService.deleteById(id);
            return ResponseEntity.ok(ApiResponse.success(null));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage(), 404));
        }
    }
}
