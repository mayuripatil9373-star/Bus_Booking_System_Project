package com.example.adminService.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.adminService.model.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {
}
