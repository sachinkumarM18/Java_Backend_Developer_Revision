package com.completableFuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.StructuredTaskScope.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public class OrderWorkFlowDemo {
	public static final Logger logger = Logger.getLogger(OrderWorkFlowDemo.class.getName());
	private static final ExecutorService executor = Executors.newFixedThreadPool(3);

	public static void main(String[] args) throws java.util.concurrent.TimeoutException {
		try {
			// Task 1 - Fetch The Product Details
			CompletableFuture<String> productFuture = CompletableFuture.supplyAsync(() -> fetchProductDetails(101),
					executor);

			// Task 2- Verify Payment
			CompletableFuture<String> paymentFuture = CompletableFuture.supplyAsync(() -> verifyPayment(5000),
					executor);

			// Task 3- Check Inventory
			CompletableFuture<String> inventoryFuture = CompletableFuture.supplyAsync(() -> checkInventry(101),
					executor);

			// Combine all Three Independent tasks
			CompletableFuture<String> orderFuture = productFuture
					.thenCombine(paymentFuture, (product, payment) -> product + "|" + payment)
					.thenCombine(inventoryFuture, (details, inventry) -> details + "|" + inventry)
					.thenApply(details -> "Order Confirmed: " + details).exceptionally(ex -> {
						logger.severe("Order Failed" + ex.getMessage());
						return "Order Processing Failed";
					});
			// Retrieve final result
			String result = orderFuture.get(10, TimeUnit.SECONDS);
			logger.info(result);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			logger.warning("Order processing interrupted");
		} catch (ExecutionException | TimeoutException e) {
			logger.severe("Unable to Complete Order: " + e.getMessage());
		} finally {
			executor.shutdown();
		}
	}

	private static String fetchProductDetails(int productId) {
		return "Product ID: " + productId;
	}

	private static String verifyPayment(double amount) {
		return "Payment Verified: " + amount;
	}

	private static String checkInventry(int productId) {
		return "Inventry Available";
	}
};