package com.example.staffService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.staffService.model.Staff;
import com.example.staffService.repository.StaffRepository;
import com.example.staffService.service.StaffService;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;
    
    @Autowired
    private StaffRepository staffRepository;

    @PostMapping
    public ResponseEntity<Staff> createStaff(@RequestBody Staff staff) {
        Staff createdStaff = staffService.createStaff(staff);
        return ResponseEntity.ok(createdStaff);
    }

    @GetMapping
    public ResponseEntity<List<Staff>> getAllStaff() {
        List<Staff> staffList = staffService.getAllStaff();
        return ResponseEntity.ok(staffList);
    }

    @PutMapping("/{staffId}")
    public ResponseEntity<Staff> updateStaff(@PathVariable int staffId, @RequestBody Staff updatedStaff) {
        Staff staff = staffService.updateStaff(staffId, updatedStaff);
        return ResponseEntity.ok(staff);
    }


     @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaffById(@PathVariable int id) {
        staffService.deleteStaffById(id);
        return ResponseEntity.noContent().build();
    }
     

     @GetMapping("/{id}")
     public Boolean validateStaff(@PathVariable int id) {
         return staffRepository.existsById(id); 
     }
}
