package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.exception.PaymentNotFoundException;
import com.example.exception.ReservationNotFoundException;
import com.example.model.Payment;
import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private PaymentRepository paymentRepository;

	@Autowired
	private RestTemplate restTemplate;

	@Override
	public ResponseDTO createPayment(RequestDTO request) {
		String reservationValidationUrl = "http://localhost:8097/reservations/" + request.getReservationId();
		Boolean isReservationValid = restTemplate.getForObject(reservationValidationUrl, Boolean.class);

		if (!isReservationValid) {
			throw new ReservationNotFoundException("Reservation not found.");
		}

		Payment payment = new Payment();
		payment.setReservationId(request.getReservationId());
		payment.setPaymentMode(request.getPaymentMode());
		payment.setAmount(request.getAmount());
		payment.setStatus(1);

		Payment savedPayment = paymentRepository.save(payment);
		return mapToResponse(savedPayment);
	}

	@Override
	public List<ResponseDTO> getAllPayments() {
		return paymentRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	public boolean validatePayment(int paymentId) {
		return paymentRepository.existsById(paymentId);
	}

	@Override
	public void deletePaymentById(int paymentId) {
		if (!paymentRepository.existsById(paymentId)) {
			throw new PaymentNotFoundException("Payment with ID " + paymentId + " not found.");
		}
		paymentRepository.deleteById(paymentId);
	}

	private ResponseDTO mapToResponse(Payment payment) {
		ResponseDTO response = new ResponseDTO();
		response.setPaymentId(payment.getPaymentId());
		response.setReservationId(payment.getReservationId());
		response.setPaymentMode(payment.getPaymentMode());
		response.setAmount(payment.getAmount());
		response.setStatus(payment.getStatus());
		return response;
	}

	@Override
	public ResponseDTO updatePayment(int paymentId, RequestDTO requestDTO) {
		Payment existingPayment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment with ID " + paymentId + " not found."));

		if (!paymentRepository.existsById(requestDTO.getReservationId())) {
			throw new RuntimeException("Reservation with ID " + requestDTO.getReservationId() + " not found.");
		}

		existingPayment.setReservationId(requestDTO.getReservationId());
		existingPayment.setPaymentMode(requestDTO.getPaymentMode());
		existingPayment.setAmount(requestDTO.getAmount());
		existingPayment.setStatus(1);

		Payment updatedPayment = paymentRepository.save(existingPayment);

		return mapToResponse(updatedPayment);
	}
}
