package com.crud.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.restapi.entity.Product;


public interface ProductRepository extends JpaRepository<Product,Integer>{
boolean existsByName(String name);  // Method to check if a student with the same name already exists
boolean existsById(int id);
	
}
//   "message": "Row was updated or deleted by another transaction (or unsaved-value mapping was incorrect): [com.crud.restapi.entity.Product#1]",
//"path": "/products/add"