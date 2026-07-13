package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.exception.PassengerNotFoundException;
import com.example.exception.ReservationNotFoundException;
import com.example.model.Passenger;
import com.example.model.PassengerRequestDTO;
import com.example.model.PassengerResponseDTO;
import com.example.repository.PassengerRepository;

@Service
public class PassengerServiceImpl implements PassengerService {

	@Autowired
	private PassengerRepository passengerRepository;

	@Autowired
	private RestTemplate restTemplate;

	private final String reservationServiceUrl = "http://localhost:8097/reservations";

	@Override
	public PassengerResponseDTO createPassenger(PassengerRequestDTO request) {
		String validateReservationUrl = reservationServiceUrl + "/" + request.getReservationId();
		Boolean isReservationValid = restTemplate.getForObject(validateReservationUrl, Boolean.class);

		if (!isReservationValid) {
			throw new ReservationNotFoundException("Reservation not found for ID: " + request.getReservationId());
		}

		Passenger passenger = new Passenger();
		passenger.setReservationId(request.getReservationId());
		passenger.setName(request.getName());
		passenger.setAge(request.getAge());
		passenger.setGender(request.getGender());

		Passenger savedPassenger = passengerRepository.save(passenger);

		return mapToResponseDTO(savedPassenger);
	}

	@Override
	public List<PassengerResponseDTO> getPassengersByReservationId(int reservationId) {
		return passengerRepository.findAll().stream().filter(passenger -> passenger.getReservationId() == reservationId)
				.map(this::mapToResponseDTO).collect(Collectors.toList());
	}

	@Override
	public void deletePassengerById(int passengerId) {
		if (!passengerRepository.existsById(passengerId)) {
			throw new PassengerNotFoundException("Passenger not found with ID: " + passengerId);
		}
		passengerRepository.deleteById(passengerId);
	}

	private PassengerResponseDTO mapToResponseDTO(Passenger passenger) {
		PassengerResponseDTO response = new PassengerResponseDTO();
		response.setPassengerId(passenger.getPassengerId());
		response.setReservationId(passenger.getReservationId());
		response.setName(passenger.getName());
		response.setAge(passenger.getAge());
		response.setGender(passenger.getGender());
		return response;
	}

	@Override
	public PassengerResponseDTO updatePassenger(int passengerId, PassengerRequestDTO requestDTO) {
		Passenger existingPassenger = passengerRepository.findById(passengerId)
				.orElseThrow(() -> new PassengerNotFoundException("Passenger with ID " + passengerId + " not found"));

		existingPassenger.setName(requestDTO.getName());
		existingPassenger.setAge(requestDTO.getAge());
		existingPassenger.setGender(requestDTO.getGender());
		existingPassenger.setReservationId(requestDTO.getReservationId());

		Passenger updatedPassenger = passengerRepository.save(existingPassenger);

		return mapToResponseDTO(updatedPassenger);
	}
	
	@Override
	public List<PassengerResponseDTO> getAllPassengers() {
		return passengerRepository.findAll().stream()
				.map(this::mapToResponseDTO)
				.collect(Collectors.toList());
	}
}
