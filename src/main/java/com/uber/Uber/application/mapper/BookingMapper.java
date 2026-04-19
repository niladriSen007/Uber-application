package com.uber.Uber.application.mapper;

import com.uber.Uber.application.dto.*;
import com.uber.Uber.application.entity.Booking;
import com.uber.Uber.application.entity.Driver;
import com.uber.Uber.application.entity.Passenger;

public class BookingMapper {

    public static Booking toBookingEntity(BookingRequest request, Passenger  passenger, Driver driver) {
        Booking.BookingStatus status = driver != null ? Booking.BookingStatus.CONFIRMED : Booking.BookingStatus.PENDING;

        return Booking.builder()
                .passenger(passenger)
                .driver(driver)
                .pickupLocationLatitude(request.getPickupLocationLatitude().toString())
                .pickupLocationLongitude(request.getPickupLocationLongitude().toString())
                .dropOffLocation(request.getDropOffLocation())
                .fare(request.getFare())
                .status(status)
                .scheduledPickupTime(request.getScheduledPickupTime())
                .build();
    }

    public static BookingResponse toBookingResponse(Booking booking) {
        return BookingResponse.builder()
                .id(booking.getId())
                .passengerId(booking.getPassenger() != null ? booking.getPassenger().getId() : null)
                .passengerName(booking.getPassenger() != null ? booking.getPassenger().getName() : null)
                .driverId(booking.getDriver() != null ? booking.getDriver().getId() : null)
                .driverName(booking.getDriver() != null ? booking.getDriver().getName() : null)
                .pickupLocationLatitude(Double.parseDouble(booking.getPickupLocationLatitude()))
                .pickupLocationLongitude(Double.parseDouble(booking.getPickupLocationLongitude()))
                .dropOffLocation(booking.getDropOffLocation())
                .status(booking.getStatus())
                .fare(booking.getFare())
                .createdAt(booking.getCreatedAt())
                .updatedAt(booking.getUpdatedAt())
                .scheduledPickupTime(booking.getScheduledPickupTime())
                .actualPickupTime(booking.getActualPickupTime())
                .completedAt(booking.getCompletedAt())
                .build();
    }

    public static void updateBookingEntity(Booking booking, BookingRequest request, Passenger passenger, Driver driver) {
        booking.setPassenger(passenger);
        booking.setDriver(driver);
        booking.setPickupLocationLatitude(request.getPickupLocationLatitude().toString());
        booking.setPickupLocationLongitude(request.getPickupLocationLongitude().toString());
        booking.setDropOffLocation(request.getDropOffLocation());
        booking.setFare(request.getFare());
        booking.setScheduledPickupTime(request.getScheduledPickupTime());

        // Update status based on driver assignment
        if (driver != null && booking.getStatus() == Booking.BookingStatus.PENDING) {
            booking.setStatus(Booking.BookingStatus.CONFIRMED);
        }
    }
}
