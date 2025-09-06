package com.Hospital.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Hospital.Entities.Bill;
import com.Hospital.Repository.BillRepository;

@Service
public class BillService {
	
	@Autowired
	private BillRepository billRepository;
	
	public Bill addBill(Bill bill) {
		return billRepository.save(bill);
	}
	
	public List<Bill> getAllBills(){
		return billRepository.findAll();
	}
	
	public Bill getBillById(Long id) {
		return billRepository.findById(id).orElseThrow(()-> new RuntimeException("Patient not found"));
	}
	
	public Bill updateBill(Bill bill) {
		return billRepository.save(bill);
	}
	
	public void deleteBill(Long id) {
		billRepository.deleteById(id);
	}
}
