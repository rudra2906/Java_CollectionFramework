package com.system.searchhistory;

import java.util.*;

public class SearchHistoryManager {
	public Set<String> recentSearchHistory() {
		Set<String> history = new LinkedHashSet<>(10);

		history.add("Meghana Foods");
		history.add("Truffles");
		history.add("Empire");
		history.add("Meghana Foods");
		history.add("A2B");
		history.add(null);
		history.add(null);
		
		return history;
	}

}
/*
 * linkedHashSet -> It is a container that store the unique elements whos insertion order is preserved
 * it uses the hashCode to maintain uniquiness. Each node simply carries two extra pointers head and tail to maintain insertion orders
 * */
