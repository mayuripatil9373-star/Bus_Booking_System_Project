package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.service.PaymentService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseDTO createPayment(@RequestBody RequestDTO request) {
        return paymentService.createPayment(request);
    }

    @GetMapping
    public List<ResponseDTO> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public boolean validatePayment(@PathVariable int id) {
        return paymentService.validatePayment(id);
    }

    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable int id) {
        paymentService.deletePaymentById(id);
    }
    
    @PutMapping("/{paymentId}")
    public ResponseEntity<ResponseDTO> updatePayment(
            @PathVariable int paymentId, @RequestBody RequestDTO requestDTO) {
        ResponseDTO updatedPayment = paymentService.updatePayment(paymentId, requestDTO);
        return ResponseEntity.ok(updatedPayment);
    }
}
