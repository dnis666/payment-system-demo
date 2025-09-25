package com.example.payment.controller;

import com.example.common.model.PaymentRequest;
import com.example.payment.service.PaymentProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentProducer producer;

    public PaymentController(PaymentProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<String> createPayment(@RequestBody PaymentRequest request) {
        producer.sendPayment(request);
        return ResponseEntity.ok("Payment queued for processing: " + request.getOrderId());
    }
}
