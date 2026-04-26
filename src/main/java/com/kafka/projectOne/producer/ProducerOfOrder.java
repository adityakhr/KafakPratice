package com.kafka.projectOne.producer;

import com.kafka.projectOne.dto.Orders;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProducerOfOrder {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendOrderEvent(Orders event) {

        kafkaTemplate.send("order-events", event.getOrderId(), event.toString());

    }
}
