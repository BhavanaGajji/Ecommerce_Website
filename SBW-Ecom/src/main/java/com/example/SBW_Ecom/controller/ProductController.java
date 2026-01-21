package com.example.SBW_Ecom.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.SBW_Ecom.entity.Product;
import com.example.SBW_Ecom.projection.ProductView;
import com.example.SBW_Ecom.service.ProductService;
@RestController
public class ProductController {
	private ProductService service;
	
	public ProductController(ProductService service) {
		this.service=service;
	}
	@GetMapping("/products")
	public List<Product> getProduct(){
		return service.getAllProducts();
	}
	@PostMapping("/products")
	public String addProduct(@RequestBody List<Product> products) {
		return service.addProduct(products);
	}
	
	@GetMapping("/products/page/{pageNumber}/size/{pageSize}")
	public List<Product> getProductsByPagination(@PathVariable int pageNumber, 
			@PathVariable int pageSize) {
		return service.getProductsByPagination(pageNumber, pageSize);
	}
	
	@GetMapping("/products/category/{name}")
	public List<ProductView> getProductByCategory(@PathVariable String name){
		return service.getProductByCategory(name);
		
	}
}
