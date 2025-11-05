package com.project1.demo.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.project1.demo.Entity.Patient;
import com.project1.demo.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;

 
    public void save(Patient patient) {
        repo.save(patient);
    }
    
    public List<Patient> getAllPatients() {
    	return repo.findAll();
    	
    }

    public Patient getPatientById(int id) {
        return repo.findById(id).orElse(null);
    }


    public void deleteById(int id) {
        repo.deleteById(id);
    }


  
    public Patient getPatientByName(String name) {
        return repo.findByName(name);
    }
}
