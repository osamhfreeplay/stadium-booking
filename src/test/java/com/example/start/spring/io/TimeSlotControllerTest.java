package com.example.start.spring.io;

import com.example.start.spring.io.entity.TimeSlot;
import com.example.start.spring.io.entity.Venue;
import com.example.start.spring.io.repository.BookingRepository;
import com.example.start.spring.io.repository.TimeSlotRepository;
import com.example.start.spring.io.repository.VenueRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class TimeSlotControllerTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    @Autowired
    private VenueRepository venueRepository;

    private MockMvc mockMvc;

    private Venue venue1;
    private Venue venue2;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        bookingRepository.deleteAll();
        timeSlotRepository.deleteAll();
        venueRepository.deleteAll();

        venue1 = new Venue();
        venue1.setVenueName("Stadium A");
        venue1.setLocation("Riyadh");
        venue1.setPricePerHour(new BigDecimal("200.00"));
        venue1 = venueRepository.save(venue1);

        venue2 = new Venue();
        venue2.setVenueName("Stadium B");
        venue2.setLocation("Jeddah");
        venue2.setPricePerHour(new BigDecimal("250.00"));
        venue2 = venueRepository.save(venue2);

        TimeSlot slot1 = new TimeSlot();
        slot1.setVenue(venue1);
        slot1.setStartTime(LocalDateTime.of(2026, 12, 5, 18, 0));
        slot1.setEndTime(LocalDateTime.of(2026, 12, 5, 19, 0));
        timeSlotRepository.save(slot1);

        TimeSlot slot2 = new TimeSlot();
        slot2.setVenue(venue2);
        slot2.setStartTime(LocalDateTime.of(2026, 12, 5, 20, 0));
        slot2.setEndTime(LocalDateTime.of(2026, 12, 5, 21, 0));
        timeSlotRepository.save(slot2);
    }

    @Test
    void getAllTimeSlots() throws Exception {
        mockMvc.perform(get("/time-slots"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].slotId").isNumber())
                .andExpect(jsonPath("$[0].venue.venueId").isNumber())
                .andExpect(jsonPath("$[0].startTime").isNotEmpty())
                .andExpect(jsonPath("$[0].endTime").isNotEmpty());
    }

    @Test
    void getTimeSlotsFilteredByVenueId() throws Exception {
        mockMvc.perform(get("/time-slots").param("venueId", venue1.getVenueId().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].venue.venueId").value(venue1.getVenueId()))
                .andExpect(jsonPath("$[0].venue.venueName").value("Stadium A"));
    }
}
