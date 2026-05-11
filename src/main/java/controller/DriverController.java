
package com.example.rapido.controller;

import com.example.rapido.dto.DriverProfileDTO;
import com.example.rapido.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @GetMapping("/profile")
    public ResponseEntity<DriverProfileDTO>
    getProfile() {

        return ResponseEntity.ok(
                driverService.getProfile(
                        "driver@gmail.com"));
    }

    @PutMapping("/availability")
    public ResponseEntity<?> updateAvailability(
            @RequestParam Boolean available) {

        driverService.updateAvailability(
                "driver@gmail.com",
                available);

        return ResponseEntity.ok(
                "Availability Updated");
    }

    @PutMapping("/online-status")
    public ResponseEntity<?> updateOnlineStatus(
            @RequestParam Boolean online) {

        driverService.updateOnlineStatus(
                "driver@gmail.com",
                online);

        return ResponseEntity.ok(
                "Online Status Updated");
    }

    @PutMapping("/location")
    public ResponseEntity<?> updateLocation(
            @RequestParam Double latitude,
            @RequestParam Double longitude) {

        driverService.updateLocation(
                "driver@gmail.com",
                latitude,
                longitude);

        return ResponseEntity.ok(
                "Location Updated");
    }
}