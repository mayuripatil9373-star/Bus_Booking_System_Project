package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.model.Bus;

@Repository
public interface BusRepository extends JpaRepository<Bus, Integer> {
}
