package com.example.start.spring.io.repository;

import com.example.start.spring.io.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}