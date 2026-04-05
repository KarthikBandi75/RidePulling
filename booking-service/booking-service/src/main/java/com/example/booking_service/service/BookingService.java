package com.example.booking_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.booking_service.dto.BookingResponse;
import com.example.booking_service.entity.Booking;
import com.example.booking_service.feign.TripDTO;
import com.example.booking_service.feign.TripFeignClient;
import com.example.booking_service.feign.UserDTO;
import com.example.booking_service.feign.UserFeignClient;
import com.example.booking_service.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TripFeignClient tripFeignClient;

    @Autowired
    private UserFeignClient userFeignClient;

    public Booking createBooking(Booking booking) {
        // Validate trip exists
        try {
            TripDTO trip = tripFeignClient.getTripById(booking.getTripId());
            if (trip == null) {
                throw new RuntimeException("Trip not found: " + booking.getTripId());
            }
            
            // Validate passenger exists
            UserDTO passenger = userFeignClient.getUserById(booking.getPassengerId());
            if (passenger == null) {
                throw new RuntimeException("Passenger not found: " + booking.getPassengerId());
            }
            
            // Check if seats available
            if (trip.getSeatsAvailable() <= 0) {
                throw new RuntimeException("No seats available for trip: " + booking.getTripId());
            }
            
            // Check booking seats don't exceed available
            if (booking.getSeatsBooked() > trip.getSeatsAvailable()) {
                throw new RuntimeException("Insufficient seats available");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error validating booking: " + e.getMessage());
        }
        
        return bookingRepository.save(booking);
    }

    public List<Booking> getPassengerBookings(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId);
    }

    public List<Booking> getTripBookings(Long tripId) {
        return bookingRepository.findByTripId(tripId);
    }

    public BookingResponse getBookingWithDetails(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));
        
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setPassengerId(booking.getPassengerId());
        response.setTripId(booking.getTripId());
        response.setSeatsBooked(booking.getSeatsBooked());
        response.setAmount(booking.getAmount());
        
        try {
            response.setPassengerInfo(userFeignClient.getUserById(booking.getPassengerId()));
            response.setTripInfo(tripFeignClient.getTripById(booking.getTripId()));
        } catch (Exception e) {
            // Log error but still return basic booking info
        }
        
        return response;
    }

    public List<BookingResponse> getPassengerBookingsWithDetails(Long passengerId) {
        List<Booking> bookings = bookingRepository.findByPassengerId(passengerId);
        return bookings.stream()
                .map(this::enrichBooking)
                .collect(Collectors.toList());
    }

    private BookingResponse enrichBooking(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setPassengerId(booking.getPassengerId());
        response.setTripId(booking.getTripId());
        response.setSeatsBooked(booking.getSeatsBooked());
        response.setAmount(booking.getAmount());
        
        try {
            response.setPassengerInfo(userFeignClient.getUserById(booking.getPassengerId()));
            response.setTripInfo(tripFeignClient.getTripById(booking.getTripId()));
        } catch (Exception e) {
            // Log error but return partial data
        }
        
        return response;
    }
}
