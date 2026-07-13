package com.example.controller;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.service.ScheduleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/schedules")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;
    

    @PostMapping
    public ResponseDTO createSchedule(@RequestBody RequestDTO requestDTO) {
        return scheduleService.createSchedule(requestDTO);
    }

    @GetMapping
    public List<ResponseDTO> getAllSchedules() {
        return scheduleService.getAllSchedules();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable int id) {
        scheduleService.deleteScheduleById(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{id}")
    public boolean validateSchedule(@PathVariable int id) {
        return scheduleService.validateSchedule(id);
    }

    @PutMapping("/{id}")
    public ResponseDTO updateSchedule(@PathVariable int id, @RequestBody RequestDTO requestDTO) {
        return scheduleService.updateSchedule(id, requestDTO);
    }
}
