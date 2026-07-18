package com.crud.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.crud.restapi.entity.Product;


public interface ProductRepository extends JpaRepository<Product,Integer>{
boolean existsByName(String name);  // Method to check if a student with the same name already exists
boolean existsById(int id);

	// Search products by category (case-insensitive)
	List<Product> findByCategoryIgnoreCase(String category);

	// Search products whose name contains the given keyword (case-insensitive)
	List<Product> findByNameContainingIgnoreCase(String keyword);

	// Find products within a given price range
	List<Product> findByPriceBetween(float minPrice, float maxPrice);
	
}
//   "message": "Row was updated or deleted by another transaction (or unsaved-value mapping was incorrect): [com.crud.restapi.entity.Product#1]",
//"path": "/products/add"
