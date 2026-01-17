package com.example.demopayment.entity;
import jakarta.persistence.*;
import lombok.*;

@lombok.Getter

@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double totalAmount;

    private String status; // PENDING, PAID, FAILED

    private String paymentMethod; // MOCK, VNPAY, MOMO
}
