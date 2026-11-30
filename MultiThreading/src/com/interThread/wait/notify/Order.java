package com.interThread.wait.notify;

public class Order {
	private String order;
	private boolean orderAvailable = false;

	public synchronized void placeOrder(String order) {
		while (orderAvailable) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}
		this.order = order;
		orderAvailable = true;

		System.out.println("Order Placed : " + order);
		notify();
	}

	public synchronized void processOrder() {
		while (!orderAvailable) {
			try {
				System.out.println(Thread.currentThread().getName() + " is waiting....");
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		System.out.println(Thread.currentThread().getName() + " processing: " + order);
		orderAvailable = false;
		notify();
	}
}
