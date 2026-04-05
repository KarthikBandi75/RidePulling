package com.example.trip_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trip_service.dto.TripResponse;
import com.example.trip_service.entity.Trip;
import com.example.trip_service.service.TripService;

@RestController
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @PostMapping("/create")
    public Trip createTrip(@RequestBody Trip trip) {
        System.out.println("create a trip"+trip);
        return tripService.createTrip(trip);
    }

    @GetMapping("/{tripId}")
    public Trip getTripById(@PathVariable Long tripId) {
        return tripService.getTripById(tripId);
    }

    @GetMapping("/{tripId}/details")
    public TripResponse getTripWithDetails(@PathVariable Long tripId) {
        return tripService.getTripWithDetails(tripId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Trip> getDriverTrips(@PathVariable Long driverId) {
        return tripService.getTripsByDriver(driverId);
    }

    @GetMapping("/driver/{driverId}/details")
    public List<TripResponse> getDriverTripsWithDetails(@PathVariable Long driverId) {
        return tripService.getDriverTripsWithDetails(driverId);
    }

    @GetMapping("/all")
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }
}
