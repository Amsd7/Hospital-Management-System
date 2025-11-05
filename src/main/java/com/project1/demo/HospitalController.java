package com.project1.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project1.demo.Entity.Appointment;
import com.project1.demo.Entity.Doctor;
import com.project1.demo.Entity.Patient;
import com.project1.demo.service.AppointmentService;
import com.project1.demo.service.DoctorService;
import com.project1.demo.service.PatientService;

@Controller
@RequestMapping("/hospital")
public class HospitalController {
	@Autowired
	private PatientService patientservice;
	@Autowired
	private DoctorService doctorservice;
	@Autowired
	private AppointmentService appointmentservice;
	
	@GetMapping("/")
	public String home() {
		return "home";
	}
	
	@GetMapping("/patients")
    public String listPatients(Model model) {
        List<Patient> patients = patientservice.getAllPatients(); // need getAllPatients() in service
        model.addAttribute("patients", patients);
        return "patients"; // patients.html
    }
	 @GetMapping("/addPatient")
	    public String showAddPatientForm(Model model) {
	        model.addAttribute("patient", new Patient());
	        return "addPatient"; // addPatient.html
	    }
	 @PostMapping("/savePatient")
	    public String savePatient(@ModelAttribute Patient patient) {
	        patientservice.save(patient);
	        return "redirect:/hospital/patients";
	    }
	 @GetMapping("/deletePatient")
	 public String deletePatient(@RequestParam("id") int id) {
	     patientservice.deleteById(id);
	     return "redirect:/hospital/patients";
	 }
	 
	 
	 //doctors
	 @GetMapping("/doctors")
	    public String listDoctors(Model model) {
	        List<Doctor> doctors = doctorservice.getAllDoctors(); // need getAllDoctors() in service
	        model.addAttribute("doctors", doctors);
	        return "doctors"; // doctors.html
	    }
	 @GetMapping("/addDoctor")
	    public String showAddDoctorForm(Model model) {
	        model.addAttribute("doctor", new Doctor());
	        return "addDoctor"; // addDoctor.html
	    }

	    @PostMapping("/saveDoctor")
	    public String saveDoctor(@ModelAttribute Doctor doctor) {
	        doctorservice.save(doctor);
	        return "redirect:/hospital/doctors";
	    }

	    @GetMapping("/deleteDoctor")
	    public String deleteDoctor(@RequestParam("id") int id)  {
	        doctorservice.deleteDoctor(id);
	        return "redirect:/hospital/doctors";
	    }
	    
	    //appointments
	    @GetMapping("/appointments")
	    public String listAppointments(Model model) {
	        List<Appointment> appointments = appointmentservice.getAllAppointments();
	        model.addAttribute("appointments", appointments);
	        return "appointments"; // appointments.html
	    }

	    @GetMapping("/bookAppointment")
	    public String showAppointmentForm(Model model) {
	        model.addAttribute("appointment", new Appointment());
	        model.addAttribute("patients", patientservice.getAllPatients());
	        model.addAttribute("doctors", doctorservice.getAllDoctors());
	        return "bookAppointment"; // bookAppointment.html
	    }

	    @PostMapping("/saveAppointment")
	    public String saveAppointment(@ModelAttribute Appointment appointment) {
	        appointmentservice.save(appointment);
	        return "redirect:/hospital/appointments";
	    }

	    @GetMapping("/deleteAppointment")
	    public String deleteAppointment(@RequestParam("id") int id) {
	        appointmentservice.deleteAppointment(id);
	        return "redirect:/hospital/appointments";
	    }
	}




