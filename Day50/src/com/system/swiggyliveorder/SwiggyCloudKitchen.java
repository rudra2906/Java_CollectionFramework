package com.system.swiggyliveorder;

import java.util.ArrayList;

public class SwiggyCloudKitchen {

	public static void main(String[] args) {
		ArrayList<String> dish = new ArrayList<>();

		dish.add("Paneer Tikka");
		dish.add("Soya Chaap");
		dish.add("Roti");
		dish.add("Paneer kolapuri");
		dish.add("Paneer Punjabi");
		dish.add(null);
		dish.add(null);
		dish.add("Paneer Tikka");

		for (String veggie : dish) {
			System.out.println("Dish: " + veggie);
		}
		System.out.println("Size: " + dish.size());

		System.out.println("Is roti present in dish: " + dish.contains("Roti"));

		System.out.println("Third Dish: " + dish.get(3));

		
		for (int index = 0; index < dish.size(); index++) {

			try {
				if (!(dish.get(index) == null)) {
					System.out.println("Dish: " + dish.get(index));
				}
			} catch (NullPointerException e) {
				System.out.println("Dish is not available");
			} catch (Exception e) {
				System.out.println("[Error] ");
			}
		}

	}

}
