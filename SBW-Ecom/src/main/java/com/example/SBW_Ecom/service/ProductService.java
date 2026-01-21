package com.example.SBW_Ecom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.SBW_Ecom.entity.Product;
import com.example.SBW_Ecom.projection.ProductView;
import com.example.SBW_Ecom.repository.ProductRepository;

@Service
public class ProductService {
 //3 ways to implement Dependency injection
	//1. Field injection
	//2. Constructor injection
	//3. Setter injection
	
	private ProductRepository repo;
	
	public ProductService(ProductRepository repo) {
		this.repo =repo;
	}
	
	public List<Product> getAllProducts(){
		return repo.findAll();
	}
	
	public String addProduct(List<Product> products) {
//		repo.save(products);
		for(Product p:products) {
			repo.save(p);
		}
		return "Product added successfully";
	}

	public List<Product> getProductsByPagination(int pageNumber, int pageSize) {
	Pageable pageable = Pageable.ofSize(pageSize).withPage(pageNumber);
	Page<Product> p = repo.findAll(pageable);
	// select * from ecom_products limit pageSize offset (pageNumber*pageSize)
	return p.getContent();
	}
	
	public List<ProductView> getProductByCategory(String name) {
		return repo.findByCategory(name);
	}
}
