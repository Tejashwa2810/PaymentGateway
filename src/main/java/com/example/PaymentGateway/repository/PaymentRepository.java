package com.example.PaymentGateway.repository;

import com.example.PaymentGateway.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}
