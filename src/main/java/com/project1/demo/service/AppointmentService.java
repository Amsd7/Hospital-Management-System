package com.project1.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project1.demo.Entity.Appointment;
import com.project1.demo.repository.AppointmentRepository;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    public void save(Appointment appointment) {
        repo.save(appointment);
    }

    public Appointment getAppointmentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteAppointment(int id) {
        repo.deleteById(id);
    }

    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    public List<Appointment> getAppointmentsByPatientId(int patientId) {
        return repo.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctorId) {
        return repo.findByDoctorId(doctorId);
    }
    
    public List<Appointment> getAppointmentsByDate(String date) {
        return repo.findByDate(date);
    }
}

