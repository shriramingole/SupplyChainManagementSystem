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

import com.example.product.Product;
import com.example.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	private ProductService service;

	@GetMapping("/api/getAllProdcut")
	public List<Product> getproduct() {

		List<Product> allproduct = service.getAllproduct();
		return allproduct;

	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> getproductbyid(@PathVariable Integer id) {

		Product byId = service.getProductById(id);
		return ResponseEntity.ok(byId);
	}

	@PostMapping
	public ResponseEntity<Product> creatproduct(@RequestBody Product product) {

		Product creatproduct = service.creatproduct(product);

		return ResponseEntity.status(HttpStatus.CREATED).body(creatproduct);

	}

	@PutMapping("/{id}")
	public ResponseEntity<Product> updateproduct(@PathVariable Integer id, @RequestBody Product productdetails) {

		Product updateProduct = service.updateProduct(id, productdetails);

		return ResponseEntity.ok(updateProduct);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Integer id){
		
		service.deleteproduct(id);
		return ResponseEntity.noContent().build();
		
		
		
	}
}
