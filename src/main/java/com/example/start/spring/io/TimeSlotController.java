package com.example.start.spring.io;

import com.example.start.spring.io.entity.TimeSlot;
import com.example.start.spring.io.repository.TimeSlotRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class TimeSlotController {

    private final TimeSlotRepository timeSlotRepository;

    public TimeSlotController(TimeSlotRepository timeSlotRepository) {
        this.timeSlotRepository = timeSlotRepository;
    }

    @GetMapping("/time-slots")
    public List<TimeSlot> getTimeSlots(@RequestParam(required = false) Integer venueId) {
        if (venueId != null) {
            return timeSlotRepository.findByVenueVenueId(venueId);
        }
        return timeSlotRepository.findAll();
    }
}
