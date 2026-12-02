package com.zepto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.zepto.response.OrderStatusResponse;
import com.zepto.service.OrderService;

@Controller
public class OrderController {

//	@GetMapping("orderStatus")
//	public String orderController(@RequestParam("orderId") String orderId, Model model) {
//		OrderStatusResponse orderStatusResponse = new OrderStatusResponse();
//		orderStatusResponse.setMessage("Your Order has been Placed");
//		orderStatusResponse.setOrderId(orderId);
//		orderStatusResponse.setOrderNumber(orderId);
//		orderStatusResponse.setOrderStatus("DELIVERED");
//		orderStatusResponse.setPaymentStatus("PAID");
//		model.addAttribute("orderResponse", orderStatusResponse);
//		System.out.println("Received Request for Order : " + orderId);
//		return "orderStatus";
// }

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping("orderStatus")
	public ModelAndView orderController(@RequestParam("orderId") String orderId) {
		System.out.println("Received request for Order : " + orderId);

		OrderStatusResponse orderStatusResponse = orderService.getOrderStatus(orderId);
		ModelAndView modelAndView = new ModelAndView("orderStatus");

		modelAndView.addObject("orderResponse", orderStatusResponse);
		return modelAndView;
	}
}
