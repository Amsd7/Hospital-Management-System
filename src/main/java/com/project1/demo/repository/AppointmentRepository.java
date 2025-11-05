package com.project1.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project1.demo.Entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    
    List<Appointment> findByPatientId(int patientId);
    List<Appointment> findByDoctorId(int doctorId);
    List<Appointment> findByDate(String date);
}

