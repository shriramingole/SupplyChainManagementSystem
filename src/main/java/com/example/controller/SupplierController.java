package com.example.controller;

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

import com.example.service.SupplierService;
import com.example.supplier.Supplier;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

	@Autowired
	private SupplierService service;

	@GetMapping
	public List<Supplier> getAllsupplier() {

		return service.getAllsupplier();

	}

	@GetMapping("/{id}")
	public ResponseEntity<Supplier> getSuuplierById(@PathVariable Integer id) {

		Supplier byid = service.getByid(id);

		return ResponseEntity.ok(byid);

	}
    
	@PostMapping
	public ResponseEntity<Supplier> CreatSupplier(@RequestBody Supplier supplier) {

		Supplier s = service.creatSupplier(supplier);

		return ResponseEntity.status(HttpStatus.CREATED).body(s);

	}
    
	@PutMapping("/{id}")
	public ResponseEntity<Supplier>UpdateSupplier(@PathVariable Integer id, @RequestBody Supplier supplierdetails){
		
		Supplier updatesupplier = service.Updatesupplier(id, supplierdetails);
		
		return ResponseEntity.ok(updatesupplier);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteSupplier(@PathVariable Integer id) {
		
		service.deletesupplier(id);
		return ResponseEntity.ok("Succesfully Delete");
		
	}
	
	
	
}
