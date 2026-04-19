package com.uber.Uber.application.service.booking;

import com.uber.Uber.application.dto.BookingResponse;

import java.util.List;
import java.util.Optional;

public interface IBookingRead {
    Optional<BookingResponse> findById(Long id);
    List<BookingResponse> findAll();
    List<BookingResponse> findByPassengerId(Long passengerId);
    List<BookingResponse> findByDriverId(Long driverId);
}
