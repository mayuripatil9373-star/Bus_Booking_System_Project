package com.example.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.service.ReservationService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping
    public ResponseDTO createReservation(@RequestBody RequestDTO request) {
        return reservationService.createReservation(request);
    }

    @GetMapping
    public List<ResponseDTO> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @DeleteMapping("/{reservationId}")
    public void deleteReservation(@PathVariable int reservationId) {
        reservationService.deleteReservationById(reservationId);
    }

    @GetMapping("/{reservationId}")
    public boolean validateReservation(@PathVariable int reservationId) {
        return reservationService.validateReservation(reservationId);
    }
    
    @PutMapping("/{reservationId}")
    public ResponseEntity<ResponseDTO> updateReservation(
            @PathVariable int reservationId, @RequestBody RequestDTO requestDTO) {
        ResponseDTO updatedReservation = reservationService.updateReservation(reservationId, requestDTO);
        return ResponseEntity.ok(updatedReservation);
    }
}


