package com.example.trip_service.dto;

import java.time.LocalDateTime;

import com.example.trip_service.feign.UserDTO;
import com.example.trip_service.feign.VehicleDTO;

public class TripResponse {
    private Long id;
    private Long driverId;
    private Long vehicalId;
    private String startLocation;
    private String endLocation;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int totalSeats;
    private int seatsAvailable;
    private double amount;
    private UserDTO driverInfo;
    private VehicleDTO vehicleInfo;

    public TripResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }

    public Long getVehicalId() { return vehicalId; }
    public void setVehicalId(Long vehicalId) { this.vehicalId = vehicalId; }

    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }

    public String getEndLocation() { return endLocation; }
    public void setEndLocation(String endLocation) { this.endLocation = endLocation; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getSeatsAvailable() { return seatsAvailable; }
    public void setSeatsAvailable(int seatsAvailable) { this.seatsAvailable = seatsAvailable; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public UserDTO getDriverInfo() { return driverInfo; }
    public void setDriverInfo(UserDTO driverInfo) { this.driverInfo = driverInfo; }

    public VehicleDTO getVehicleInfo() { return vehicleInfo; }
    public void setVehicleInfo(VehicleDTO vehicleInfo) { this.vehicleInfo = vehicleInfo; }
}
