package com.system.flipkartorderprice;

import java.util.ArrayList;

public class Product {

	public static void main(String[] args) {
		ArrayList<Double> productPrice = new ArrayList<>();
		productPrice.add(260.0);
		productPrice.add(3000.0);
		productPrice.add(4999.0);
		productPrice.add(429.0);
		productPrice.add(560.0);
		productPrice.add(2360.0);
		productPrice.add(260.0);
		productPrice.add(2450.0);

		productPrice.add(1, 3240.8);

		productPrice.set(7, 3000.0);

		productPrice.remove(productPrice.size() - 1);

		ArrayList<Double> filteredList = processing(productPrice);

		for (double list : filteredList) {
			System.out.println(list);
		}

	}

	public static ArrayList<Double> processing(ArrayList<Double> list) {
		ArrayList<Double> updatedProductPrice = new ArrayList<>();
		for (double amount : list) {
			if (amount > 1000) {
				updatedProductPrice.add(amount);
			}
		}
		return updatedProductPrice;
	}

}
