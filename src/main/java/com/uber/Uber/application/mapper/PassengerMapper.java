package com.uber.Uber.application.mapper;

import com.uber.Uber.application.dto.PassengerRequest;
import com.uber.Uber.application.dto.PassengerResponse;
import com.uber.Uber.application.entity.Passenger;

public class PassengerMapper {
    public static Passenger toPassengerEntity(PassengerRequest request){
        return Passenger.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public static PassengerResponse toPassengerResponse(Passenger entity){
        return PassengerResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static void updatePassengerEntity(Passenger passenger, PassengerRequest request){
        passenger.setName(request.getName());
        passenger.setEmail(request.getEmail());
        passenger.setPhoneNumber(request.getPhoneNumber());
    }
}
