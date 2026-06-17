package com.example.shop.model;

import lombok.Data;

@Data
public class Order {
    private String orderId;
    private Long productId;
    private int buyQuantity;
    private double totalPrice;
    private String status; // PENDING(待出货), SHIPPED(已出货)
}