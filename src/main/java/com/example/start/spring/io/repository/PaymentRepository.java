package com.example.start.spring.io.repository;

import com.example.start.spring.io.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}