package com.interThread.wait.notify;

public class Consumer implements Runnable {
	private Order order;

	public Consumer(Order order) {
		this.order = order;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 2; i++) {
			order.processOrder();
		}
	}

}
