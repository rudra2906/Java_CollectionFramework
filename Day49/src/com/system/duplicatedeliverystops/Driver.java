package com.system.duplicatedeliverystops;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		RouteService route = new RouteService();
		LinkedList<String> deliveryRoute = route.getDeliveryStops();

		System.out.println(deliveryRoute.get(3));

		for (String routes : deliveryRoute) {
			if (routes.length() > 6) {
				System.out.println(routes);
			}
		}
	}
}

/*
 * * Driver Class:
 * 
 * Fetch the list and print the stop at position 3 using get(3).
 * 
 * Iterate through the LinkedList using a for-each loop and print all stops
 * whose names have more than 6 characters.
 * 
 * In a comment block, state the time complexity of get(3) in LinkedList vs.
 * ArrayList and explain why.
 * 
 * the time complexity of get() method in Array list is O(1) because it stores the data in contiguously.
 * and tc of get() method in LinkedList is O(n) because it store data not in contagious but in node which is link to each other via address so first 
 * need to tranverse from starting 
 * 
 */
