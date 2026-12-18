package com.rays.autowiringConstructor;

public class Order {

	private Inventory inventory;
	private Payment payment;

	public Order(Inventory inventory, Payment payment) {
		this.inventory = inventory;
		this.payment = payment;

	}

	public void order(int item) {

		double perBook = 100.0;

		double payAmt = item * perBook;

		int remainingStock = inventory.sold(item);
		double remainingBalance = payment.pay(payAmt);

		System.out.println("perBook amt is: " + perBook);
		System.out.println("total item to be order: " + item);
		System.out.println("total payAmt is: " + payAmt);
		System.out.println("remaining balance is: " + remainingBalance);
		System.out.println("remainingStock is: " + remainingStock);
		System.out.println("order confirmed");
	}
}
