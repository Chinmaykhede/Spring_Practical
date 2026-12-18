package com.rays.autowiringConstructor;

public class Payment {

	private double balance;

	public Payment(double balance) {
		this.balance = balance;
	}

	public double pay(double amt) {

		if (amt > this.balance) {
			throw new RuntimeException("Balance not Available");

		}

		this.balance = this.balance - amt;

		return this.balance;
	}
}
