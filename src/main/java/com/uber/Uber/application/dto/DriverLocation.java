package com.uber.Uber.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverLocation {
    private Integer driverId;
    private Double latitude;
    private Double longitude;
}
