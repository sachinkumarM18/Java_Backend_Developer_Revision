package com.zepto.service;

import org.springframework.stereotype.Service;

import com.zepto.response.OrderStatusResponse;

@Service
public class OrderService {
	public OrderStatusResponse getOrderStatus(String orderId) {
		System.out.println("OrderService.getOrderStatus() and order id" + orderId);

		OrderStatusResponse orderStatusResponse = new OrderStatusResponse();
		orderStatusResponse.setMessage("Your order has been delivered successfully!");
		orderStatusResponse.setOrderId(orderId);
		orderStatusResponse.setOrderNumber("ZEPTO-" + orderId);
		orderStatusResponse.setOrderStatus("DELIVERED");
		orderStatusResponse.setPaymentStatus("PAID");

		return orderStatusResponse;

	}
}
