package com.project1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

	 Patient findByName(String name);
	
	 

}
