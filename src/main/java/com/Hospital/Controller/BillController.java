package com.Hospital.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Hospital.Entities.Bill;
import com.Hospital.Service.BillService;

@RestController
@RequestMapping("/api/bill")
public class BillController {
	
	@Autowired
	private BillService billService;
	
	@PostMapping("/add")
	public ResponseEntity<Bill> addBill(@RequestBody Bill bill){
		return new ResponseEntity<>(billService.addBill(bill),HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<List<Bill>> getAllBill(){
		return new ResponseEntity<>(billService.getAllBills(),HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Bill> getBillById(@PathVariable Long id){
		return new ResponseEntity<>(billService.getBillById(id),HttpStatus.OK);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Bill> updateBill(@PathVariable Long id, @RequestBody Bill bill){
		bill.setId(id);
		return new ResponseEntity<Bill>(billService.updateBill(bill),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteBill(@PathVariable Long id) {
	    billService.deleteBill(id);
	    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}	
}
