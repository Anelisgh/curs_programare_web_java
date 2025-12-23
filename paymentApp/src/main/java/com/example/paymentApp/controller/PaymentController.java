package com.example.paymentApp.controller;


import com.example.paymentApp.dto.PaymentRequest;
import com.example.paymentApp.dto.PaymentResponse;
import com.example.paymentApp.exception.PaymentAlreadyCancelledException;
import com.example.paymentApp.exception.PaymentNotFoundException;
import com.example.paymentApp.model.PaymentType;
import com.example.paymentApp.model.StatusType;
import com.example.paymentApp.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@Validated
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> addPayment(@RequestBody @Valid PaymentRequest paymentRequest){
        PaymentResponse response = paymentService.create(paymentRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getPayment(@RequestParam(required = false) PaymentType paymentType,
                                                            @RequestParam(required = false) StatusType statusType){
        List<PaymentResponse> payments = paymentService.getPayments(paymentType, statusType);
        return ResponseEntity.ok(payments);
    }

    @PutMapping("/cancel")
    public ResponseEntity<Object> cancelPayment(@RequestBody PaymentRequest paymentRequest) {
        try {
            PaymentResponse paymentResponse = paymentService.cancelPayment(paymentRequest);
            return ResponseEntity.ok(paymentResponse);
        } catch (PaymentNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (PaymentAlreadyCancelledException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


}
