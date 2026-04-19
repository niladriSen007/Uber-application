package com.uber.Uber.application.service.passenger;

import com.uber.Uber.application.dto.PassengerResponse;

import java.util.List;
import java.util.Optional;

public interface IPassengerRead {
    Optional<PassengerResponse> findById(Long id);
    List<PassengerResponse> findAll();
    Optional<PassengerResponse> findByEmail(String email);
}
