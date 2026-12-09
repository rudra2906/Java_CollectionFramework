package com.system.interanalset;

import java.util.HashSet;
import java.util.Set;

public class Order {

	public static void main(String[] args) {
		Set<String> order = new HashSet<>();
		
		order.add("chole bhature");
		order.add("chole chawal");
		order.add("Chur Chur Naan");
		order.add("Dal Bati");
		order.add("Paneer Punjabi");
		order.add(null);
		order.add(null);
		order.add("chole bhature");
		
		System.out.println(order);
	}
	
}
