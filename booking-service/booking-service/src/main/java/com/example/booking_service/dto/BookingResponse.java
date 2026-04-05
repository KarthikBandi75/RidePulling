package com.example.booking_service.dto;

import com.example.booking_service.feign.TripDTO;
import com.example.booking_service.feign.UserDTO;

public class BookingResponse {
    private Long id;
    private Long passengerId;
    private Long tripId;
    private int seatsBooked;
    private double amount;
    private UserDTO passengerInfo;
    private TripDTO tripInfo;

    public BookingResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }

    public Long getTripId() { return tripId; }
    public void setTripId(Long tripId) { this.tripId = tripId; }

    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public UserDTO getPassengerInfo() { return passengerInfo; }
    public void setPassengerInfo(UserDTO passengerInfo) { this.passengerInfo = passengerInfo; }

    public TripDTO getTripInfo() { return tripInfo; }
    public void setTripInfo(TripDTO tripInfo) { this.tripInfo = tripInfo; }
}
