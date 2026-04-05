package com.example.booking_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "trip-service", url = "${feign.trip.url:http://localhost:8002}")
public interface TripFeignClient {

    @GetMapping("/trips/{tripId}")
    TripDTO getTripById(@PathVariable Long tripId);
}
