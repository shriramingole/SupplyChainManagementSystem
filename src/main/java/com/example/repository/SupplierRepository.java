package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.supplier.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {

}
