package com.Hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Hospital.Entities.Bill;

public interface BillRepository extends JpaRepository<Bill, Long>{

}
