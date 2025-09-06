package com.Hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Hospital.Entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}
