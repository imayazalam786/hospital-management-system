package com.Hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Hospital.Entities.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
