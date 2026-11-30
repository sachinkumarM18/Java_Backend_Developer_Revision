package com.ReentrantLock.practicalExample;

import java.util.concurrent.locks.ReentrantLock;

public class Product {
	private int availableStock = 2;
	private final ReentrantLock lock = new ReentrantLock();

	public void purchaseProduct(int product) {
		lock.lock();
		try {
			if (availableStock >= product) {
				System.out.println(Thread.currentThread().getName() + " Processing Products Details");
				System.out.println(Thread.currentThread().getName() + " Product Purchase Successfully..");
				availableStock -= product;
				System.out.println("Available Stock : " + availableStock);
			} else {
				System.out.println("Insuffiecite Product Available");
			}
		} finally {
			lock.unlock();
		}
	}

	public static void main(String[] args) {
		Product product = new Product();
		Thread t1 = new Thread(() -> product.purchaseProduct(1), "Customer-1");
		Thread t2 = new Thread(() -> product.purchaseProduct(1), "Customer-2");

		t2.start();
		t1.start();
	}

}
