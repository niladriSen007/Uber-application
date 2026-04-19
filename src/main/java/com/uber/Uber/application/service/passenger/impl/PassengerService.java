package com.uber.Uber.application.service.passenger.impl;

import com.uber.Uber.application.dto.PassengerRequest;
import com.uber.Uber.application.dto.PassengerResponse;
import com.uber.Uber.application.entity.Passenger;
import com.uber.Uber.application.mapper.PassengerMapper;
import com.uber.Uber.application.repository.PassengerRepository;
import com.uber.Uber.application.service.passenger.IPassenger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PassengerService implements IPassenger {

    private final PassengerRepository passengerRepository;

    @Override
    @Transactional(readOnly = true)
    public Optional<PassengerResponse> findById(Long id) {
        return passengerRepository.findById(id)
                .map(passenger -> PassengerMapper.toPassengerResponse((Passenger) passenger));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PassengerResponse> findAll() {
        return passengerRepository.findAll().stream().map(passenger -> PassengerMapper.toPassengerResponse((Passenger) passenger)).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PassengerResponse> findByEmail(String email) {
        return passengerRepository.findByEmail(email)
                .map(passenger -> PassengerMapper.toPassengerResponse((Passenger) passenger));
    }

    @Override
    public PassengerResponse create(PassengerRequest request) {
        if (passengerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Passenger with email " + request.getEmail() + " already exists");
        }

        Passenger passenger = PassengerMapper.toPassengerEntity(request);
        Passenger savedPassenger = passengerRepository.save(passenger);
        return PassengerMapper.toPassengerResponse(savedPassenger);
    }

    @Override
    public PassengerResponse update(Long id, PassengerRequest request) {
        Passenger passenger = passengerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Passenger not found with id: " + id));

        // Check if email is being changed and if new email already exists
        if (!passenger.getEmail().equals(request.getEmail()) &&
                passengerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Passenger with email " + request.getEmail() + " already exists");
        }

        PassengerMapper.updatePassengerEntity(passenger, request);
        Passenger updatedPassenger = passengerRepository.save(passenger);
        return PassengerMapper.toPassengerResponse(updatedPassenger);
    }

    @Override
    public void deleteById(Long id) {
        if (!passengerRepository.existsById(id)) {
            throw new IllegalArgumentException("Passenger not found with id: " + id);
        }
        passengerRepository.deleteById(id);
    }
}
