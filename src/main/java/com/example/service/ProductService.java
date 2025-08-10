package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exception.ResourceNotFoundException;
import com.example.product.Product;
import com.example.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	public List<Product> getAllproduct() {

		List<Product> allproduct = repo.findAll();

		return allproduct;

	}

	public Product getProductById(Integer id) {

		return repo.findById(id).get();

	}

	public Product creatproduct(Product product) {

		Product save = repo.save(product);

		return save;
	}

	public Product updateProduct(Integer id, Product productdetails) {

		Product product = getProductById(id);

		product.setName(productdetails.getName());
		product.setPrice(productdetails.getPrice());
		product.setQuantity(productdetails.getQuantity());
		product.setSupplier(productdetails.getSupplier());

		return repo.save(product);

	}

	public void deleteproduct(Integer id) {

		repo.deleteById(id);
	}

}
