package com.system.searchhistory;

import java.util.*;

public class Driver {

	public static void main(String[] args) {

		SearchHistoryManager historyManager = new SearchHistoryManager();

		Set<String> history = historyManager.recentSearchHistory();

		System.out.println("Size: " + history.size());

		for (String histories : history) {
			System.out.println(histories);
		}

		System.out.println(history.remove("Empire"));

		history.add("Corner House");
		for (String histories : history) {
			System.out.println("updated: "+ histories);
		}
		
	}

}
/*
 * because it store the elements by using the hashCode and bitwise
 * operator other wise time complexity will be O(n) for writing and reading. and it uses the capacity and the custom capacity is given in 2s power thats why
 * for 10 it is 16 and threashold is give 12 and doubly linked list maintains insertion 
 * order.
 */