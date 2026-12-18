package com.rays.autowiringConstructor;

public class Inventory {

	private int bookStock;

	public Inventory(int bookStock) {
		this.bookStock = bookStock;

	}

	public int sold(int items) {

		this.bookStock = this.bookStock - items;

		return this.bookStock;
	}
}
