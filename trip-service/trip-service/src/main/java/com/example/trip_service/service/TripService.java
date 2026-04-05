package com.example.trip_service.service;

import com.example.trip_service.entity.Trip;
import com.example.trip_service.feign.VehicleFeignClient;
import com.example.trip_service.feign.UserFeignClient;
import com.example.trip_service.feign.VehicleDTO;
import com.example.trip_service.feign.UserDTO;
import com.example.trip_service.repository.TripRepository;
import com.example.trip_service.dto.TripResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private VehicleFeignClient vehicleFeignClient;

    @Autowired
    private UserFeignClient userFeignClient;

    public Trip createTrip(Trip trip) {
        // Validate driver exists and is valid driver
        try {
            UserDTO driver = userFeignClient.getUserById(trip.getDriverId());
            if (driver == null) {
                throw new RuntimeException("Driver not found: " + trip.getDriverId());
            }
            
            if (!driver.getRole().equals("DRIVER")) {
                throw new RuntimeException("User is not a driver: " + trip.getDriverId());
            }
            
            // Validate vehicle exists and belongs to driver
            VehicleDTO vehicle = vehicleFeignClient.getVehicleById(trip.getVehicalId());
            if (vehicle == null) {
                throw new RuntimeException("Vehicle not found: " + trip.getVehicalId());
            }
            
            if (!vehicle.getDriverId().equals(trip.getDriverId())) {
                throw new RuntimeException("Vehicle does not belong to driver");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error validating trip: " + e.getMessage());
        }
        
        trip.setSeatsAvailable(trip.getTotalSeats());
        return tripRepository.save(trip);
    }

    public Trip getTripById(Long tripId) {
        return tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found: " + tripId));
    }

    public TripResponse getTripWithDetails(Long tripId) {
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found: " + tripId));
        
        TripResponse response = new TripResponse();
        response.setId(trip.getId());
        response.setDriverId(trip.getDriverId());
        response.setVehicalId(trip.getVehicalId());
        response.setStartLocation(trip.getStartLocation());
        response.setEndLocation(trip.getEndLocation());
        response.setStartTime(trip.getStartTime());
        response.setEndTime(trip.getEndTime());
        response.setTotalSeats(trip.getTotalSeats());
        response.setSeatsAvailable(trip.getSeatsAvailable());
        response.setAmount(trip.getAmount());
        
        try {
            response.setDriverInfo(userFeignClient.getUserById(trip.getDriverId()));
            response.setVehicleInfo(vehicleFeignClient.getVehicleById(trip.getVehicalId()));
        } catch (Exception e) {
            // Log error but return basic trip info
        }
        
        return response;
    }

    public List<TripResponse> getDriverTripsWithDetails(Long driverId) {
        List<Trip> trips = tripRepository.findByDriverId(driverId);
        return trips.stream()
                .map(this::enrichTrip)
                .collect(Collectors.toList());
    }

    private TripResponse enrichTrip(Trip trip) {
        TripResponse response = new TripResponse();
        response.setId(trip.getId());
        response.setDriverId(trip.getDriverId());
        response.setVehicalId(trip.getVehicalId());
        response.setStartLocation(trip.getStartLocation());
        response.setEndLocation(trip.getEndLocation());
        response.setStartTime(trip.getStartTime());
        response.setEndTime(trip.getEndTime());
        response.setTotalSeats(trip.getTotalSeats());
        response.setSeatsAvailable(trip.getSeatsAvailable());
        response.setAmount(trip.getAmount());
        
        try {
            response.setDriverInfo(userFeignClient.getUserById(trip.getDriverId()));
            response.setVehicleInfo(vehicleFeignClient.getVehicleById(trip.getVehicalId()));
        } catch (Exception e) {
            // Log error but return partial data
        }
        
        return response;
    }

    public List<Trip> getTripsByDriver(Long driverId) {
        return tripRepository.findByDriverId(driverId);
    }

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }
}
