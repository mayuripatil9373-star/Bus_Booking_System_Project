package com.example.service;


import java.util.List;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;

public interface ReservationService {
    ResponseDTO createReservation(RequestDTO request);
    List<ResponseDTO> getAllReservations();
    void deleteReservationById(int reservationId);
    boolean validateReservation(int reservationId);
	ResponseDTO updateReservation(int reservationId, RequestDTO requestDTO);
}
