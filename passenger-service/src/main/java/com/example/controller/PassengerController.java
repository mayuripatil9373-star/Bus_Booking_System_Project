package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.model.PassengerRequestDTO;
import com.example.model.PassengerResponseDTO;
import com.example.service.PassengerService;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/passengers")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @PostMapping
    public ResponseEntity<PassengerResponseDTO> createPassenger(@RequestBody PassengerRequestDTO request) {
        PassengerResponseDTO createdPassenger = passengerService.createPassenger(request);
        return ResponseEntity.ok(createdPassenger);
    }

    @GetMapping
    public List<PassengerResponseDTO> getAllPassengers() {
        return passengerService.getAllPassengers();
    }
    
    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<List<PassengerResponseDTO>> getPassengersByReservationId(@PathVariable int reservationId) {
        List<PassengerResponseDTO> passengers = passengerService.getPassengersByReservationId(reservationId);
        return ResponseEntity.ok(passengers);
    }

    @DeleteMapping("/{passengerId}")
    public ResponseEntity<String> deletePassenger(@PathVariable int passengerId) {
        passengerService.deletePassengerById(passengerId);
        return ResponseEntity.ok("Passenger with ID " + passengerId + " deleted successfully.");
    }
    
    @PutMapping("/{passengerId}")
    public ResponseEntity<PassengerResponseDTO> updatePassenger(@PathVariable int passengerId, @RequestBody PassengerRequestDTO requestDTO) {
        PassengerResponseDTO updatedPassenger = passengerService.updatePassenger(passengerId, requestDTO);
        return ResponseEntity.ok(updatedPassenger);
    }
}
