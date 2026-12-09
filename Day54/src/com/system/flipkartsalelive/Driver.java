package com.system.flipkartsalelive;

import java.util.ArrayList;
import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		ArrayList<OrderEvent> order = new ArrayList<>();
//		
//		order.add(new OrderEvent("ru29", "", 0,"premium"));  
//		order.add(new OrderEvent("ru29", "8770400437", 2929.0,"premium")); // dropped
//		order.add(new OrderEvent("ru29", "8770445988", 2929.0,"premium")); //dropped
//		order.add(new OrderEvent("ru9", "4570400437", 929.0,"gold"));  // collison .equal check 
//		order.add(new OrderEvent("yy9", "8980400497", 72649.0,"standard")); // kept
//		order.add(new OrderEvent("TA", "9286712988", 2906,"standard")); // collison kept .equals check

		System.out.println();
		
	
		order.add(new OrderEvent("ru29", "", 0,"premium"));   // hash value kept at bucket

		order.add(new OrderEvent("ru29", "8770400437", 2929.0,"premium")); // hash value same -> equals -> duplicate

		order.add(new OrderEvent("ru9", "4570400437", 929.0,"gold")); // collision -> hash value different kept at bucket

		order.add(new OrderEvent("ru29", "8770445988", 2929.0,"standard")); // hash value different bucket

		order.add(new OrderEvent("yy9", "8980400497", 72649.0,"gold")); //collision hash same -> equals -> different

		order.add(new OrderEvent("TA", "9286712988", 2906,"Standard")); // hash same -> equals different
	
		
		OrderDeduplication uniqueOrders = new OrderDeduplication();
		HashSet<OrderEvent> orders =uniqueOrders.orderProcess(order);
		System.out.println("Size of Orders: "+orders.size());
		orders.contains(orders);
//		for( OrderEvent  i : orders) 
//		{
//			System.out.println(i.getOrderId() +" | Bucket Tag:  " + i.getBucketTag()  );
//		}
				
	}
}
