package com.example.SBW_Ecom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.SBW_Ecom.entity.Order;
import com.example.SBW_Ecom.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="Order Controller")
public class OrderController{

	@Autowired
	public OrderService service;
	
	@PostMapping("/orders")
	public String createOrder(@RequestBody Order order) {
		return service.createOrder(order);
	}
	
	@Operation(summary="Get all orders",description="Retrieve a list of orders")
	@GetMapping("/orders")
	public List<Order> getOrders(){
		return service.getAllOrders();
	}
}
