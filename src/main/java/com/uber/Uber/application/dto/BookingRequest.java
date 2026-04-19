package com.uber.Uber.application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    @NotNull(message = "Passenger ID is required")
    private Long passengerId;

    private Long driverId;

    @NotNull(message = "Pickup location lat is required")
    private Double pickupLocationLatitude;

    @NotNull(message = "Pickup location long is required")
    private Double pickupLocationLongitude;

    @NotNull(message = "Pickup location is required")
    private String pickupLocation;

    private String dropOffLocation;

    private BigDecimal fare; // nees to be calculated separately

    private LocalDateTime scheduledPickupTime;
}
