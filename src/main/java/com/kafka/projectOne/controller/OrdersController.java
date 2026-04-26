package com.kafka.projectOne.controller;


import com.kafka.projectOne.dto.Orders;
import com.kafka.projectOne.producer.ProducerOfOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class OrdersController {

    private final ProducerOfOrder producerOfOrder;

    @PostMapping
    public String placeOrder(
            @RequestBody Orders order
    ) {
        producerOfOrder.sendOrderEvent(order);
        return "Order placed successfully";
    }
}
