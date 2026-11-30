package com.interThread.wait.notify;

public class Driver {

	public static void main(String[] args) {
		Order order = new Order();
		Thread producer = new Thread(new Producer(order), "Producer");

		Thread consumer1 = new Thread(new Consumer(order), "Consumer-1");
		Thread consumer2 = new Thread(new Consumer(order), "Consumer-2");

		consumer1.start();
		consumer2.start();
		producer.start();
	}

}
