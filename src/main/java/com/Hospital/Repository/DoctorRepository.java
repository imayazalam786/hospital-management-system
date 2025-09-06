package com.Hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Hospital.Entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}
