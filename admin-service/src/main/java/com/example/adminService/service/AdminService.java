package com.example.adminService.service;

import java.util.List;

import com.example.adminService.model.Admin;

public interface AdminService {
    Admin createAdmin(Admin admin);

    List<Admin> getAllAdmins();

    Admin getAdminById(int id);

    void deleteAdminById(int id);

	Admin updateAdmin(int id, Admin admin);
}
