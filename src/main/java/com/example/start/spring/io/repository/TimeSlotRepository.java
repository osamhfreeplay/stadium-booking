package com.example.start.spring.io.repository;

import com.example.start.spring.io.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Integer> {
    List<TimeSlot> findByVenueVenueId(Integer venueId);
}