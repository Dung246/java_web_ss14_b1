package com.example.java_web_ss14_b1.controller;

import com.example.java_web_ss14_b1.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/pay")
    public String pay() {
        try {
            paymentService.processPayment(1L, 1L, 100);
            return "Thanh toán thành công";
        } catch (Exception e) {
            return "Thanh toán thất bại: " + e.getMessage();
        }
    }
}