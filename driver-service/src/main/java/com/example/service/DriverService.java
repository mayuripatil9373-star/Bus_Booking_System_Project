package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exception.DriverNotFoundException;
import com.example.model.Driver;
import com.example.repository.DriverRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public Driver createDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Optional<Driver> getDriverById(int id) {
        return driverRepository.findById(id);
    }

    public void deleteDriverById(int id) {
        driverRepository.deleteById(id);
    }
    
    public Driver updateDriver(int driverId, Driver updatedDriver) {
        Driver existingDriver = driverRepository.findById(driverId)
                .orElseThrow(()  -> new DriverNotFoundException("Driver not found with ID: " + driverId));

        existingDriver.setName(updatedDriver.getName());
        existingDriver.setLicenseNumber(updatedDriver.getLicenseNumber());
        existingDriver.setPhoneNo(updatedDriver.getPhoneNo());

        return driverRepository.save(existingDriver);
    }

}
