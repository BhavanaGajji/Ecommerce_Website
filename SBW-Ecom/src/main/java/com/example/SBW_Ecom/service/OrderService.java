package com.example.SBW_Ecom.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SBW_Ecom.entity.Order;
import com.example.SBW_Ecom.repository.OrderRepository;

@Service
public class OrderService {
	
	@Autowired
	public OrderRepository repo;

	public String createOrder(Order order) {
		repo.save(order);
		return "Order added successfully";
	}
	
	public List<Order> getAllOrders() {
		return repo.findAll();
		
	}
}
