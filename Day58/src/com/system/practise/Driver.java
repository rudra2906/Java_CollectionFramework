package com.system.practise;

import java.util.*;
public class Driver {

	public static void main(String[] args) {
		
		Order c1 = new Order("zomato", 4.5);
		Order c2 = new Order("blinkit",5.0);
		Order c3 = new Order("zomato", 4.5);
		Order c4 = new Order("zepto", 4.2);
		Set<Order> orders = new TreeSet<>();
		
		orders.add(c1);
		orders.add(c2);
		orders.add(c3);
		orders.add(c4);
		
		// if not implements  comparable then it will give the ClassCasteException
		
		for( Order o: orders ) 
		{
			System.out.println(o.toString());
		}
		
	}
}
