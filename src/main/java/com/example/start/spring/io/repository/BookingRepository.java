package com.example.start.spring.io.repository;

import com.example.start.spring.io.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}