package com.example.staffService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.staffService.exception.StaffNotFoundException;
import com.example.staffService.model.Staff;
import com.example.staffService.repository.StaffRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

	@Autowired
	private StaffRepository staffRepository;

	public Staff createStaff(Staff staff) {
		return staffRepository.save(staff);
	}

	public List<Staff> getAllStaff() {
		return staffRepository.findAll();
	}

	public Optional<Staff> getStaffById(int id) {
		return staffRepository.findById(id);
	}

	public void deleteStaffById(int id) {
		staffRepository.deleteById(id);
	}

	public Staff updateStaff(int staffId, Staff updatedStaff) {
		Staff existingStaff = staffRepository.findById(staffId)
				.orElseThrow(() -> new StaffNotFoundException("Staff not found with ID: " + staffId));
		existingStaff.setName(updatedStaff.getName());
		existingStaff.setPhoneNo(updatedStaff.getPhoneNo());
		existingStaff.setRole(updatedStaff.getRole());
		return staffRepository.save(existingStaff);
	}

}
