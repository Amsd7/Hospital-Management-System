package com.project1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{
	Doctor findByName(String name);

}
