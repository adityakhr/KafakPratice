package com.kafka.projectOne.consumer;

import com.kafka.projectOne.dto.Orders;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentConsumer {

    @KafkaListener(topics = "order-events")
    public void consume(String event) {

        System.out.println("Received order: " + event);

    }
}