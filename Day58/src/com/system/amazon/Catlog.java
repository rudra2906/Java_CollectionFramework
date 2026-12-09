package com.system.amazon;

import java.util.*;

public class Catlog {

	public static void main(String[] args) {

		Product p1 = new Product("TSHIRT-BLU-M-001", "TShirt", "Top of Male", 989);
		Product p2 = new Product("Shirt-BLU-M-001", "Shirt", "Top of Male", 9869);
		Product p3 = new Product("TSHIRT-Black-M-002", "TShirt", "Top of Male", 999);
		Product p4 = new Product("SweatShirt", "Sweater", "upper", 78798);
		Product p5 = new Product("SweatShirt", "sweater", "upper", 78798);
		Product p6 = new Product("Jacket-0", "Jacket", "upper-coat", 9000);
		Product p7 = new Product("Jacket-1", "Jacket", "upper-coat", 9000);
		Product p8 = new Product("SweatShirt", "Sweater", "upper", 78798);
		TreeSet<Product> products = new TreeSet<>();

		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		products.add(p7);
		products.add(p8);

		System.out.println("Size: " + products.size());

		for (Product product : products) {
			System.out.println(product);
		}
		System.out.println(products.descendingSet());

	}

}

/*
 * Explain in 2 lines why "Monitor" sorts before "mouse" in Java's
 * String.compareTo() and what happens if you omit the skuCode tie-breaker.
 * 
 * because comparison is done with the ASCII value and java is case sensitive if
 * i remove the sku code tie breaker then it will consider as the same and will
 * not add
 * 
 */
