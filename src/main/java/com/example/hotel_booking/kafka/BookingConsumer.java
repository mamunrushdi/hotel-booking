package com.example.hotel_booking.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class BookingConsumer {

    @KafkaListener(topics = "booking-events", groupId = "booking-group")
    public void consume(String message) {
        System.out.println("📥 Received booking event: " + message);
    }
}
