package com.system.swiggydelivery;

import java.util.*;

public class TravellingRoute {

	public static void main(String args[]) {
		LinkedList<String> locations = new LinkedList<>();

		locations.add("BTM 2nd Stage.");
		locations.add("Silk Board");
		locations.add("HSR Sector 2");
		locations.add("Kormangala 4th Block");
		locations.add("Kormangala Techie Ganesh");

		// inserting new address at 2nd index 
		locations.add(1, "Forum Mall"); // tc-> O(1) to add element in between but to reach
		// there tc will be O(n) so O(1)+ O(n)

		// update at index3
		locations.set(2, "Stage 1 13th cross");

		// remove by index and by value

		locations.remove(1); // tc -> O(1)+O(n)
		locations.remove("Kormangala 4th Block"); // tc -> O(1) + O(n)

		int count = 0;
		for (String location : locations) {
			System.out.println(location+ " Count: "+ count++);
		}
	}

}

/*
 * In Comments: Explain in 2 lines why looping through a LinkedList using 
 * for (int i = 0; i < list.size(); i++) { list.get(i); } degrades to $O(n^2)$ 
 * time complexity, whereas using an Iterator or enhanced for loop runs in $O(n)$.
 * 
 * because in linked list data is not stored contagious it need to traverse from start to 
 * reach to the elements 
 */
