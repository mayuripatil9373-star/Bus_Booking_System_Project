package com.example.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.exception.ReservationNotFoundException;
import com.example.exception.ScheduleNotFoundException;
import com.example.exception.UserNotFoundException;
import com.example.model.RequestDTO;
import com.example.model.Reservation;
import com.example.model.ResponseDTO;
import com.example.repository.ReservationRepository;

@Service
public class ReservationServiceImpl implements ReservationService {

	@Autowired
	private ReservationRepository reservationRepository;

	@Autowired
	private RestTemplate restTemplate;

	@Override
	public ResponseDTO createReservation(RequestDTO request) {
		String userValidationUrl = "http://localhost:8091/users/" + request.getUserId();
		String scheduleValidationUrl = "http://localhost:8096/schedules/" + request.getScheduleId();

		Boolean isUserValid = restTemplate.getForObject(userValidationUrl, Boolean.class);
		Boolean isScheduleValid = restTemplate.getForObject(scheduleValidationUrl, Boolean.class);

		if (!isUserValid) {
			throw new UserNotFoundException("Invalid User ID or Schedule ID.");
		}
		
		if (!isScheduleValid) {
			throw new ScheduleNotFoundException("Invalid User ID or Schedule ID.");
		}

		Reservation reservation = new Reservation();
		reservation.setUserId(request.getUserId());
		reservation.setScheduleId(request.getScheduleId());
		reservation.setReservationDate(LocalDate.now());
		reservation.setTotalPrice(request.getTotalPrice());
		reservation.setStatus(request.getStatus());

		Reservation savedReservation = reservationRepository.save(reservation);

		return mapToResponse(savedReservation);
	}

	@Override
	public List<ResponseDTO> getAllReservations() {
		return reservationRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	public void deleteReservationById(int reservationId) {
		if (!reservationRepository.existsById(reservationId)) {
			throw new ReservationNotFoundException("Reservation with ID " + reservationId + " not found.");
		}
		reservationRepository.deleteById(reservationId);
	}

	@Override
	public boolean validateReservation(int reservationId) {
		return reservationRepository.existsById(reservationId);
	}

	private ResponseDTO mapToResponse(Reservation reservation) {
		ResponseDTO response = new ResponseDTO();
		response.setReservationId(reservation.getReservationId());
		response.setUserId(reservation.getUserId());
		response.setScheduleId(reservation.getScheduleId());
		response.setReservationDate(reservation.getReservationDate());
		response.setTotalPrice(reservation.getTotalPrice());
		response.setStatus(reservation.getStatus());
		return response;
	}
	
	@Override
	public ResponseDTO updateReservation(int reservationId, RequestDTO requestDTO) {
	    Reservation existingReservation = reservationRepository.findById(reservationId).orElseThrow(
	        () -> new ReservationNotFoundException("Reservation with ID " + reservationId + " not found.")
	    );

	    String userValidationUrl = "http://localhost:8091/users/" + requestDTO.getUserId();
	    Boolean isUserValid = restTemplate.getForObject(userValidationUrl, Boolean.class);

	    if (isUserValid == null || !isUserValid) {
	        throw new RuntimeException("User with ID " + requestDTO.getUserId() + " not found.");
	    }

	    String scheduleValidationUrl = "http://localhost:8096/schedules/" + requestDTO.getScheduleId();
	    Boolean isScheduleValid = restTemplate.getForObject(scheduleValidationUrl, Boolean.class);

	    if (isScheduleValid == null || !isScheduleValid) {
	        throw new RuntimeException("Schedule with ID " + requestDTO.getScheduleId() + " not found.");
	    }

	    existingReservation.setUserId(requestDTO.getUserId());
	    existingReservation.setScheduleId(requestDTO.getScheduleId());
	    existingReservation.setTotalPrice(requestDTO.getTotalPrice());
	    existingReservation.setStatus(requestDTO.getStatus());

	    Reservation updatedReservation = reservationRepository.save(existingReservation);

	   return mapToResponse(updatedReservation);
	}

}
