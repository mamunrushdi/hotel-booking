package com.example.hotel_booking.service;

import com.example.hotel_booking.kafka.BookingProducer;
import com.example.hotel_booking.model.Booking;
import com.example.hotel_booking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingProducer bookingProducer;

    public Booking createBooking(Booking booking) {
        booking.setStatus("CREATED");
        Booking savedBooking = bookingRepository.save(booking);

        // Send event to Kafka
        bookingProducer.sendBookingEvent("Booking created: " + savedBooking.getId());

        return savedBooking;
    }
}
