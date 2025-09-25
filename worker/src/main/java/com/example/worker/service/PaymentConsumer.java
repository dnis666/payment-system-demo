package com.example.worker.service;

import com.example.common.model.PaymentRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {

    @RabbitListener(queues = "${rabbitmq.queue:payments-queue}")
    public void consume(PaymentRequest request) {
        System.out.println("Processing payment: " + request.getOrderId() +
                           " | Amount: " + request.getAmount());
        // Aqui você poderia salvar no PostgreSQL e MongoDB
    }
}
