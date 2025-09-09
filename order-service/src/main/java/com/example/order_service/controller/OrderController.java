package com.example.order_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_service.client.PaymentClient;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final PaymentClient paymentClient;

    public OrderController(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    @GetMapping("/place/{orderId}")
    public String placeOrder(@PathVariable String orderId) {
        // Logic to place order
        String paymentResponse = paymentClient.makePayment(orderId);
        return "Order " + orderId + " placed. " + paymentResponse;
    }
}
