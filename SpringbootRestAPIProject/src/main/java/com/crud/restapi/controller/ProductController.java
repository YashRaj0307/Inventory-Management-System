package com.crud.restapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crud.restapi.entity.Product;
//import com.crud.restapi.exception.ProductAlreadyExistsException;
//import com.crud.restapi.exception.ProductNotFoundException;
import com.crud.restapi.repository.ProductRepository;


@RestController
public class ProductController {
	
	@Autowired
	ProductRepository repository;
	@GetMapping("/products")
	public List<Product> getAllProducts() {
		List<Product> product =repository.findAll();
		return product; 
	}
	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id) {
		  return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
	    
	}
	
	@PostMapping("/products/add")
	public Product addProduct(@RequestBody Product product) {
		//boolean exists = repository.existsByName(product.getName());
//		if (exists) {
//			throw new ProductAlreadyExistsException("Student with name '" + product.getName() + "' already exists");
//		}
			return repository.save(product);
	}
	
	@PutMapping("/products/update/{id}")
	public Product updateProduct(@PathVariable int id) {
		 Product existing = repository.findById(id)
	                .orElse(null);  //Throw(() -> new ProductNotFoundException("Product with id "+ id+"not found");

//	        if (updatedData.getName() != null) existing.setName(updatedData.getName());
//	        if (updatedData.getGpa() != 0.0f) existing.setGpa(updatedData.getGpa());
//	        if (updatedData.getBranch() != null) existing.setBranch(updatedData.getBranch());

	        return repository.save(existing);
	}
	
	@DeleteMapping("/products/delete/{id}")
	public String deleteProduct(@PathVariable int id) {
//		 if (!repository.existsById(id)) {
//	            throw new ProductNotFoundException("product with name '" + product.getName() + "' already exists");
//	        }
//	        repository.deleteById(id);
	        return "Product with ID " + id + " deleted successfully";
	}

	@GetMapping("/products/search/category/{category}")
	public List<Product> getProductsByCategory(@PathVariable String category) {
		return repository.findByCategoryIgnoreCase(category);
	}

	@GetMapping("/products/search")
	public List<Product> searchProductsByName(@RequestParam String keyword) {
		return repository.findByNameContainingIgnoreCase(keyword);
	}

	@GetMapping("/products/price-range")
	public List<Product> getProductsByPriceRange(@RequestParam float min, @RequestParam float max) {
		return repository.findByPriceBetween(min, max);
	}
}
