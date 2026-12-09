package com.system.duplicatedeliverystops;

import java.util.LinkedList;

public class RouteService {

	public LinkedList<String> getDeliveryStops() {
		LinkedList<String> stops = new LinkedList<>();

		stops.add("Bengaluru");
		stops.add("Chennai");
		stops.add("Hyderabad");
		stops.add("Bengaluru");
		stops.add("Mumbai");
		stops.add("Delhi");
		return stops;

	}

}
/*
 * Question 3: Duplicate Delivery Stops & Traversal Filter Service Class
 * (RouteService): Create a method getDeliveryStops() that returns a
 * LinkedList<String> containing "Bengaluru", "Chennai", "Hyderabad",
 * "Bengaluru", "Mumbai", "Delhi" (testing order preservation and duplicates).
 * 
 * Driver Class:
 * 
 * Fetch the list and print the stop at position 3 using get(3).
 * 
 * Iterate through the LinkedList using a for-each loop and print all stops
 * whose names have more than 6 characters.
 * 
 * In a comment block, state the time complexity of get(3) in LinkedList vs.
 * ArrayList and explain why.
 */
