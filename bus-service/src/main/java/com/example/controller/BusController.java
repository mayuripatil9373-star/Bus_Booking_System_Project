package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.repository.BusRepository;
import com.example.service.BusService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/buses")
public class BusController {

    @Autowired
    private BusService busService;
    

    @Autowired
    private BusRepository busRepository;

    @PostMapping("/saveBus")
    public ResponseDTO saveBus(@RequestBody RequestDTO request) {
        return busService.createBus(request);
    }

    @GetMapping
    public List<ResponseDTO> getAllBuses() {
        return busService.getAllBuses();
    }

    @DeleteMapping("/{busId}")
    public ResponseEntity<Void> deleteBus(@PathVariable int busId) {
        busService.deleteBusById(busId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{id}")
    public Boolean validateBus(@PathVariable int id) {
        return busRepository.existsById(id);
    }
    
    @PutMapping("/{busId}")
    public ResponseEntity<ResponseDTO> updateBus(@PathVariable int busId, @RequestBody RequestDTO request) {
        ResponseDTO updatedBus = busService.updateBus(busId, request);
        return ResponseEntity.ok(updatedBus);
    }


}
