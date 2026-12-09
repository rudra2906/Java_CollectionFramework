package com.system.practise1;

public class Products implements Comparable<Products> {// if we will not implements the comparable
	// interface then ClassCasteException will be throws if we will try to add
	// elements in the treeSet

	private String productName;
	private String productId;

	public Products(String productName, String productId) {
		this.productName = productName;
		this.productId = productId;
	}

	@Override
	public String toString() {
		return "Product Name: " + this.productName + " ProductId : " + this.productId;
	}

	@Override
	public int compareTo(Products p) {
		System.out.print("Comparing : " + this.productName + " Product to : " + p.productName);
		int result = this.productName.compareTo(p.productName);
		System.out.println("Result: " + result);
		if (result != 0) {
			return result;
		}
		return this.productId.compareTo(p.productId);
	}

}
