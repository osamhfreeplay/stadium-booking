package com.example.start.spring.io;

import com.example.start.spring.io.entity.Customer;
import com.example.start.spring.io.entity.TimeSlot;
import com.example.start.spring.io.entity.Venue;
import com.example.start.spring.io.repository.CustomerRepository;
import com.example.start.spring.io.repository.TimeSlotRepository;
import com.example.start.spring.io.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public CommandLineRunner initData(CustomerRepository customerRepo, VenueRepository venueRepo, TimeSlotRepository slotRepo) {
		return args -> {
			if (customerRepo.count() == 0) {
				Customer customer = new Customer("أحمد محمد", "ahmed@example.com", "0501234567");
				customerRepo.save(customer);

				Venue venue1 = new Venue();
				venue1.setVenueName("ملعب 1");
				venue1.setLocation("الرياض حي اليرموك");
				venue1.setPricePerHour(new BigDecimal("150.00"));
				venueRepo.save(venue1);

				Venue venue2 = new Venue();
				venue2.setVenueName("ملعب 2");
				venue2.setLocation("الرياض اليرموك");
				venue2.setPricePerHour(new BigDecimal("200.00"));
				venueRepo.save(venue2);

				TimeSlot slot1 = new TimeSlot();
				slot1.setVenue(venue1);
				slot1.setStartTime(LocalDateTime.now().plusHours(1));
				slot1.setEndTime(LocalDateTime.now().plusHours(2));
				slotRepo.save(slot1);

				TimeSlot slot2 = new TimeSlot();
				slot2.setVenue(venue2);
				slot2.setStartTime(LocalDateTime.now().plusHours(3));
				slot2.setEndTime(LocalDateTime.now().plusHours(4));
				slotRepo.save(slot2);
			}
		};
	}
}