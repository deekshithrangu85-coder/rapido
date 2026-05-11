package com.example.rapido.service;

import com.example.rapido.dto.DriverProfileDTO;

public interface DriverService {

    DriverProfileDTO getProfile(String email);

    void updateAvailability(
            String email,
            Boolean available);

    void updateOnlineStatus(
            String email,
            Boolean online);

    void updateLocation(
            String email,
            Double latitude,
            Double longitude);
}
