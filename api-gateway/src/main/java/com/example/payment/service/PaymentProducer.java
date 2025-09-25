package com.example.payment.service;

import com.example.common.model.PaymentRequest;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private final RabbitTemplate rabbitTemplate;

    public PaymentProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendPayment(PaymentRequest request) {
        rabbitTemplate.convertAndSend("payments-exchange", "payments-routing-key", request);
        System.out.println("Payment queued: " + request.getOrderId() + " | Amount: " + request.getAmount());
    }
}
