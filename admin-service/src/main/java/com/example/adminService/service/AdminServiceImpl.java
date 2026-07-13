package com.example.adminService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.adminService.exception.AdminNotFoundException;
import com.example.adminService.model.Admin;
import com.example.adminService.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminRepository adminRepository;

	@Override
	public Admin createAdmin(Admin admin) {
		return adminRepository.save(admin);
	}

	@Override
	public List<Admin> getAllAdmins() {
		return adminRepository.findAll();
	}

	@Override
	public Admin getAdminById(int id) {
		return adminRepository.findById(id)
				.orElseThrow(() -> new AdminNotFoundException("Admin not found with id " + id));
	}

	@Override
	public void deleteAdminById(int id) {
		if (!adminRepository.existsById(id)) {
			throw new AdminNotFoundException("Admin not found with id " + id);
		}
		adminRepository.deleteById(id);
	}

	@Override
	public Admin updateAdmin(int id, Admin admin) {
		Admin existingAdmin = adminRepository.findById(id)
				.orElseThrow(() -> new AdminNotFoundException("Admin with ID " + id + " not found"));

		if (admin.getUsername() != null) {
			existingAdmin.setUsername(admin.getUsername());
		}
		if (admin.getPassword() != null) {
			existingAdmin.setPassword(admin.getPassword());
		}

		return adminRepository.save(existingAdmin);
	}
}
