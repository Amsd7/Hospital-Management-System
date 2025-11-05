package com.project1.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project1.demo.Entity.Doctor;
import com.project1.demo.Entity.Patient;
import com.project1.demo.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository repo;
	
	public void save(Doctor doctor) {
		repo.save(doctor);
	}
	
	public Doctor getDoctorById(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public void deleteDoctor(int id) {
		repo.deleteById(id);
	}
	
    public List<Doctor> getAllDoctors() {
    	return repo.findAll();
	}
	public Doctor getDoctorByName(String name) {
		return repo.findByName(name);
	}

}
