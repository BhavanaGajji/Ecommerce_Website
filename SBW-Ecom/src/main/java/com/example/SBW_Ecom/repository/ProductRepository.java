package com.example.SBW_Ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SBW_Ecom.entity.Product;
import com.example.SBW_Ecom.projection.ProductView;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
	
//	List<Product> findByCategory(String category);
	// JPA will create implementation for this method based on method name
	// Generate query: SELECT * FROM ecom_products WHERE category = ?
	// Executed when this method is called
		// Return data as List<Product>
		// JPA -> Hibernate -> JDBC -> SQL
	List<ProductView> findByCategory(String category);
	//select product_name,price from ecom_products where category = ?;
	
	Product findByName(String name);
}
