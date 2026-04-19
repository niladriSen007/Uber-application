package com.uber.Uber.application.service.location;

import com.uber.Uber.application.dto.DriverLocation;

import java.util.List;

public interface ILocation {

    Boolean saveDriverLocation(Integer driverId, Double latitude, Double longitude);

    List<DriverLocation> getNearbyDrivers(Double latitude, Double longitude, Double radius);
}
