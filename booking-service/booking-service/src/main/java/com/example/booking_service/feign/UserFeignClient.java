package com.example.booking_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", url = "${feign.user.url:http://localhost:8001}")
public interface UserFeignClient {

    @GetMapping("/users/{userId}")
    UserDTO getUserById(@PathVariable Long userId);
}
