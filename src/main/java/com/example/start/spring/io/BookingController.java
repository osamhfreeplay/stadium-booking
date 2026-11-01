package com.example.start.spring.io;

import com.example.start.spring.io.entity.Booking;
import com.example.start.spring.io.repository.BookingRepository;
import com.example.start.spring.io.repository.CustomerRepository;
import com.example.start.spring.io.repository.TimeSlotRepository;
import com.example.start.spring.io.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private VenueRepository venueRepository;

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }


    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody BookingRequest request) {
        Booking booking = new Booking();
        booking.setCustomer(customerRepository.findById(request.userId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found")));
        booking.setVenue(venueRepository.findById(request.venueId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venue not found")));
        booking.setTimeSlot(timeSlotRepository.findById(request.slotId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Time slot not found")));
        if (request.status() != null) {
            booking.setStatus(request.status());
        }
        return bookingRepository.save(booking);
    }

    public record BookingRequest(Integer userId, Integer venueId, Integer slotId, String status) {
    }
}