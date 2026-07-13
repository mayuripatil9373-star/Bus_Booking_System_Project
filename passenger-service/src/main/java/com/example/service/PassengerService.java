package com.example.service;


import java.util.List;

import com.example.model.PassengerRequestDTO;
import com.example.model.PassengerResponseDTO;

public interface PassengerService {
    PassengerResponseDTO createPassenger(PassengerRequestDTO request);

    List<PassengerResponseDTO> getPassengersByReservationId(int reservationId);

    void deletePassengerById(int passengerId);

	PassengerResponseDTO updatePassenger(int passengerId, PassengerRequestDTO requestDTO);

	List<PassengerResponseDTO> getAllPassengers();
}
