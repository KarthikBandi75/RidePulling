package com.example.booking_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.booking_service.dto.BookingResponse;
import com.example.booking_service.entity.Booking;
import com.example.booking_service.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/passenger/{passengerId}")
    public List<Booking> getPassengerBookings(@PathVariable Long passengerId) {
        return bookingService.getPassengerBookings(passengerId);
    }

    @GetMapping("/passenger/{passengerId}/details")
    public List<BookingResponse> getPassengerBookingsWithDetails(@PathVariable Long passengerId) {
        return bookingService.getPassengerBookingsWithDetails(passengerId);
    }

    @GetMapping("/{bookingId}/details")
    public BookingResponse getBookingWithDetails(@PathVariable Long bookingId) {
        return bookingService.getBookingWithDetails(bookingId);
    }

    @GetMapping("/trip/{tripId}")
    public List<Booking> getTripBookings(@PathVariable Long tripId) {
        return bookingService.getTripBookings(tripId);
    }
}
