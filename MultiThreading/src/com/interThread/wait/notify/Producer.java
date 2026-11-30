package com.interThread.wait.notify;

public class Producer implements Runnable {
	private Order order;

	public Producer(Order order) {
		this.order = order;
	}

	@Override
	public void run() {
		order.placeOrder("Order-101");
		order.placeOrder("Order-102");
		order.placeOrder("Order-103");
	}

}
