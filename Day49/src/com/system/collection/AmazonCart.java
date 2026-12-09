package com.system.collection;

public class AmazonCart {

	public static void main(String[] args) {

		// storing the data
		String cart[] = { "Toothpaste", "toothbrush", "Hairoil", "Wafers" };

		// processing the data
		for (int index = 0; index < cart.length; index++) {
			String temp = cart[index].toLowerCase();
			cart[index] = temp;
		}

		for (String cartList : cart) {
			System.out.println("Cartelements: " + cartList);
		}

		System.out.println(cart);
	}

}
/*
 *  

 * collection --> we store the(container) multiple data and process it 
 * hirecrch of collection 
 */