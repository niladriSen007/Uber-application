package com.uber.Uber.application.service.booking;

import com.uber.Uber.application.dto.BookingRequest;
import com.uber.Uber.application.dto.BookingResponse;
import com.uber.Uber.application.entity.Booking;

public interface IBookingWrite {
    BookingResponse create(BookingRequest request);
    BookingResponse update(Long id, BookingRequest request);
    BookingResponse updateStatus(Long id, Booking.BookingStatus status);
    Boolean acceptRide(Long id, Long driverId);
    void deleteById(Long id);
}
