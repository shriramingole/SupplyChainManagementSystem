package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.repository.SupplierRepository;
import com.example.supplier.Supplier;

@Service
public class SupplierService {

	@Autowired
	private SupplierRepository repository;

	public List<Supplier> getAllsupplier() {

		return repository.findAll();
	}

	public Supplier getByid(Integer id) {
		return repository.findById(id).get();

	}

	public Supplier creatSupplier(Supplier supplier) {

	    Supplier save1 = repository.save(supplier);
	    return save1;
	}

	public Supplier Updatesupplier(Integer id, Supplier supplierdetails) {

		Supplier supplier = getByid(id);
		supplier.setName(supplierdetails.getName());
		supplier.setAddress(supplierdetails.getAddress());
		supplier.setContactNumber(supplierdetails.getContactNumber());
		supplier.setProducts(supplierdetails.getProducts());

		return repository.save(supplier);

	}
	
	public void deletesupplier(Integer id) {
		
		repository.deleteById(id);;
	}

}
