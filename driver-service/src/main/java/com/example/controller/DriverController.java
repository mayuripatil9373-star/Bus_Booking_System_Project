package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.model.Driver;
import com.example.repository.DriverRepository;
import com.example.service.DriverService;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;
    

    @Autowired
    private DriverRepository driverRepository;


    @PostMapping
    public ResponseEntity<Driver> createDriver(@RequestBody Driver driver) {
        Driver createdDriver = driverService.createDriver(driver);
        return ResponseEntity.ok(createdDriver);
    }

    @GetMapping
    public ResponseEntity<List<Driver>> getAllDrivers() {
        List<Driver> drivers = driverService.getAllDrivers();
        return ResponseEntity.ok(drivers);
    }

    @PutMapping("/{driverId}")
    public ResponseEntity<Driver> updateDriver(@PathVariable int driverId, @RequestBody Driver updatedDriver) {
        Driver driver = driverService.updateDriver(driverId, updatedDriver);
        return ResponseEntity.ok(driver);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriverById(@PathVariable int id) {
        driverService.deleteDriverById(id);
        return ResponseEntity.noContent().build();
    }
    

    @GetMapping("/{id}")
    public Boolean validateDriver(@PathVariable int id) {
        return driverRepository.existsById(id); // Returns true or false
    }
}
