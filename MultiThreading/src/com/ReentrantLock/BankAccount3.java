package com.ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class BankAccount3 {
	private final ReentrantLock lock = new ReentrantLock();

	public void withdraw() {
		lock.lock();
		try {
			System.out.println("Withdraw method acquired lock");
			checkBalance();
		} finally {
			lock.unlock();
		}
	}

	public void checkBalance() {
		lock.lock();
		try {
			System.out.println("Check Balance is Acquired lock");
		} finally {
			lock.unlock();
		}
	}

	public static void main(String[] args) {
		BankAccount3 bank3 = new BankAccount3();
		Thread t1 = new Thread(() -> bank3.withdraw(), "Customer-1");
		t1.start();
	}

}
