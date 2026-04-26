package com.kafka.projectOne.dto;

import lombok.ToString;

@ToString
public class Orders {
    private String orderId;
    private String productId;
    private Integer quantity;

    public String getOrderId() {
        return orderId;
    }
    public String getProductId() {
        return productId;
    }
    public Integer getQuantity() {
        return quantity;
    }
}
