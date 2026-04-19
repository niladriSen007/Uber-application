package com.uber.Uber.application.service.passenger;

import com.uber.Uber.application.dto.PassengerRequest;
import com.uber.Uber.application.dto.PassengerResponse;

public interface IPassengerWrite {
    PassengerResponse create(PassengerRequest request);
    PassengerResponse update(Long id, PassengerRequest request);
    void deleteById(Long id);
}
