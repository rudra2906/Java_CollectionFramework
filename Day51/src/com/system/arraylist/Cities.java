package com.system.arraylist;

import java.util.ArrayList;

public class Cities {

	public static void main(String[] args) {
		ArrayList<String> city = new ArrayList<>();
		
		city.add("Delhi");
		city.add("Blr");
		city.add("CHE");
		city.add("BPL");
		city.add("HYD");
		city.add("Indore");
		
		System.out.println(city);
		city.remove(3);
		System.out.println(city);
	}
}
