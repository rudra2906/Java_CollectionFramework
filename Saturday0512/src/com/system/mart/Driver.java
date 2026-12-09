package com.system.mart;

import java.util.*;

public class Driver {

	public static void main(String args[]) {
		Delivery d1 = new Delivery("ru1", "462032", "rudy", 5486);
		Delivery d2 = new Delivery("ru2", "462031", "rudy", 586);
		Delivery d3 = new Delivery("ru3", "462030", "rudy", 486);
		Delivery d4 = new Delivery("ru4", "462029", "rudy", 548);
		Delivery d5 = new Delivery("ru5", "462028", "rudy", 546);
		Delivery d6 = new Delivery("ru6", "462027", "rudy", 56);
		Delivery d7 = new Delivery("ru7", "462026", "rudy", 864);
		Delivery d8 = new Delivery("ru8", "462025", "rudy", 386);
		Delivery d9 = new Delivery("ru9", "465675", "rudy", 974);

		Delivery d10 = new Delivery("kli1", "461334", "tanu", 6482);

		HashSet<Delivery> deliveries = new HashSet<>(64);
		deliveries.add(d1);
		deliveries.add(d2);
		deliveries.add(d3);
		deliveries.add(d4);
		deliveries.add(d5);
		deliveries.add(d6);
		deliveries.add(d7);
		deliveries.add(d8);

//		d1.setOrderId("rset");
		d2.setCustomerName("yash");
		deliveries.add(d9);
		deliveries.add(d10);
		deliveries.add(d1);
		deliveries.add(d1);
		deliveries.add(d1);
		System.out.println(deliveries.size());
		System.out.println(deliveries.remove(d1));
		deliveries.remove(d2);
		deliveries.remove(d3);
		deliveries.remove(d4);
		deliveries.remove(d5);
		deliveries.remove(d8);

		System.out.println(deliveries.size());
	}

}
