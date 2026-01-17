package com.example.demopayment.api;

import com.example.demopayment.entity.Order;
import com.example.demopayment.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pay")
public class PaymentController {
final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    // tao don hang
    @PostMapping("/create")
    public Order CreateOrder(@RequestParam double amount) {
        return paymentService.CreateOrder(amount);
    }

    // gia lap callback thanh cong

    @GetMapping("/success")
    public Order PaymentSeccess(@RequestParam Long orderId) {
        return paymentService.PaymentSuccess(orderId);
    }

    @GetMapping("/fail")
    public Order PaymentFail(@RequestParam Long orderId) {
        return paymentService.PaymentFailure(orderId);
    }

}
