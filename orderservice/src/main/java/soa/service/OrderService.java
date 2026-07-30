package soa.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import soa.model.OrderItems;
import soa.model.Order;
import soa.repository.OrderRepository;

@Service
public class OrderService {

	OrderRepository OR;
	
	public OrderService(OrderRepository OR)
	{
		this.OR = OR;
	}
	
	//Place a order
	public Object placeOrder(Order orders)
	{
		Map<String, Object> response = new HashMap<>();
		try
		{
			for(OrderItems item : orders.getItems())
				item.setOrders(orders); //Set Parent Reference
			
			OR.save(orders); //Insert Operation
			
			response.put("orderId", orders.getOrderId());
			response.put("status", "Order Placed Successfully");
		}catch(Exception e)
		{
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		
		return response;	
	}
}
