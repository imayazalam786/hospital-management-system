package com.Hospital.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Hospital.Entities.Doctor;
import com.Hospital.Repository.DoctorRepository;

@Service
public class DoctorService {
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}
	
	public List<Doctor> getAllDoctors(){
		return doctorRepository.findAll();
	}
	
	public Doctor getDoctorById(Long id) {
		return doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("Doctor not found"));
	}
	
	public Doctor updateDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}
	
	public void deleteDoctor(Long id) {
		doctorRepository.deleteById(id);
	}
}
