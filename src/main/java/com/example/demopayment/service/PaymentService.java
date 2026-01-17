package com.example.demopayment.service;

import com.example.demopayment.entity.Order;
import com.example.demopayment.repo.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final OrderRepository orderRepository;

    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public Order CreateOrder(Double amount) {
        Order order = new Order();
        order.setTotalAmount(amount);
        order.setStatus("pending");
        order.setPaymentMethod("MOCK");
        return orderRepository.save(order);


    }

    // gia lap thanh toan

    public Order PaymentSuccess(Long orderId) {
        Order order= orderRepository.findById(orderId).orElseThrow();
        order.setStatus("Paid");
        return orderRepository.save(order);
    }

    // thanh toan fail

    public Order PaymentFailure(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow();
        order.setStatus("Failed");
        return orderRepository.save(order);
    }
}
