package com.example.trip_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "vehicle-service", url = "http://localhost:8083")
public interface VehicleFeignClient {

    @GetMapping("/vehicles/{vehicleId}")
    VehicleDTO getVehicleById(@PathVariable Long vehicleId);
}
