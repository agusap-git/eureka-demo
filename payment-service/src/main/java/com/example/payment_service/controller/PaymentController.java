package com.example.payment_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @GetMapping("/pay/{orderId}")
    public String makePayment(@PathVariable String orderId) {
        // Logic to process payment
        return "Payment processed for order " + orderId;
    }   
}
