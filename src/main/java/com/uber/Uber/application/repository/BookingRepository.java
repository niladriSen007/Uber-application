package com.uber.Uber.application.repository;

import com.uber.Uber.application.entity.Booking;
import com.uber.Uber.application.entity.Driver;
import com.uber.Uber.application.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Object> findByPassenger(Passenger passenger);

    Optional<Object> findByDriver(Driver driver);
}
