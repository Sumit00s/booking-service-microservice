package com.example.demo.service;

import com.example.demo.entity.Booking;
import com.example.demo.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    public Booking bookTicket(Booking booking) {
        // Generate unique PNR number
        String pnr = "PNR" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        booking.setPnrNumber(pnr);
        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public Booking getBookingByPnr(String pnrNumber) {
        return bookingRepository.findByPnrNumber(pnrNumber);
    }

    public String cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking == null) {
            return "Booking not found!";
        }
        if (booking.getStatus().equals("CANCELLED")) {
            return "Booking already cancelled!";
        }
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
        return "Booking cancelled successfully!";
    }
}