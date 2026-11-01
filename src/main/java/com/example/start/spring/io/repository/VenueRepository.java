package com.example.start.spring.io.repository;

import com.example.start.spring.io.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Integer> {
}