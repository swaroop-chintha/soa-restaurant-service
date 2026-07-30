package soa.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.model.Order;
import soa.service.OrderService;

@RestController
@RequestMapping("api")
public class OrderController {

	OrderService OS;
	
	public OrderController(OrderService OS)
	{
		this.OS = OS;
	}
	
	@PostMapping("orders")
	public Object orders(@RequestBody Order orders)
	{
		return OS.placeOrder(orders);
	}
}
