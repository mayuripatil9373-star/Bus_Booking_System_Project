package com.example.service;


import java.util.List;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;

public interface PaymentService {
    ResponseDTO createPayment(RequestDTO request);
    List<ResponseDTO> getAllPayments();
    boolean validatePayment(int paymentId);
    void deletePaymentById(int paymentId);
	ResponseDTO updatePayment(int paymentId, RequestDTO requestDTO);
}
