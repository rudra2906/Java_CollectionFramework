package com.system.amazon;

public class Product implements Comparable<Product> {

	private String skuCode;
	private String productName;
	private String categoryName;
	private Double price;

	public Product(String skuCode, String productName, String categoryName, double price) {
		this.skuCode = validateNonNull(skuCode);
		this.productName = validateNonNull(productName);
		this.categoryName = validateNonNull(categoryName);
		this.price = validate(price);
	}

	private double validate(double value) {
		if (value > 0) {
			return value;
		} else {
			System.out.println("[Error] price is negative.");
			return 0;
		}

	}

	public String getSkuCode() {
		return this.skuCode;
	}

	public String getProductName() {
		return this.productName;
	}

	public String getCategoryName() {
		return this.categoryName;
	}

	public double getPrice() {
		return price;
	}

	private String validateNonNull(String value) {

		if (value == null) {
			System.out.println("[Error] value is null");
			return "Not Defined";
		} else {
			return value;
		}
	}

	@Override
	public String toString() {
		return  " Product Name: " + this.productName + " Category Name: "
				+ this.categoryName + "Price: " + this.price+ "Sku Code: " + this.skuCode +"\n";
	}

	@Override
	public int compareTo(Product p) {
		int result = this.productName.compareTo(p.productName);
		if (result == 0) {
			result = this.price.compareTo(p.price);
			if (result == 0) {
				return this.skuCode.compareTo(p.skuCode);
			}
		}
		return result;
	}

}
