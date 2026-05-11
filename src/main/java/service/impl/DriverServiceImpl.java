package com.example.rapido.service.impl;

import com.example.rapido.dto.DriverProfileDTO;
import com.example.rapido.entity.Driver;
import com.example.rapido.repository.DriverRepository;
import com.example.rapido.service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DriverServiceImpl
        implements DriverService {

    private final DriverRepository driverRepository;

    @Override
    public DriverProfileDTO getProfile(String email) {

        Driver driver = driverRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        DriverProfileDTO dto =
                new DriverProfileDTO();

        dto.setFullName(driver.getFullName());
        dto.setPhone(driver.getPhone());
        dto.setVehicleNumber(driver.getVehicleNumber());
        dto.setVehicleModel(driver.getVehicleModel());
        dto.setVehicleType(driver.getVehicleType());

        return dto;
    }

    @Override
    public void updateAvailability(
            String email,
            Boolean available) {

        Driver driver = driverRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        driver.setAvailable(available);

        driverRepository.save(driver);

        log.info("Availability updated {}", email);
    }

    @Override
    public void updateOnlineStatus(
            String email,
            Boolean online) {

        Driver driver = driverRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        driver.setOnline(online);

        driverRepository.save(driver);

        log.info("Online status updated {}", email);
    }

    @Override
    public void updateLocation(
            String email,
            Double latitude,
            Double longitude) {

        Driver driver = driverRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));

        driver.setCurrentLatitude(latitude);
        driver.setCurrentLongitude(longitude);

        driverRepository.save(driver);

        log.info("Location updated {}", email);
    }
}