package com.system.surgedelivery;

import java.util.TreeSet;

public class Driver {

	public static void main(String args[]) throws Exception {

		DeliveryPartner partner1 = new DeliveryPartner("p1", "vidit", 15, 4.2);
		DeliveryPartner partner2 = new DeliveryPartner("p2", "ishit", 21, 22.0);
		DeliveryPartner partner3 = new DeliveryPartner("p4", "vipul", 15, 10.8);
		DeliveryPartner partner4 = new DeliveryPartner("p3", "vikas", 15, 10.8);
		DeliveryPartner partner5 = new DeliveryPartner("p1", "vidit", 15, 4.2);

		TreeSet<DeliveryPartner> deliveryPartner = new TreeSet<>();
		deliveryPartner.add(partner1);
		deliveryPartner.add(partner2);
		deliveryPartner.add(partner3);
		deliveryPartner.add(partner4);
		deliveryPartner.add(partner5);

		System.out.println("Size of delivery Partner: " + deliveryPartner.size());

		for (DeliveryPartner partners : deliveryPartner) {
			System.out.println(partners);
		}
	}

}
/*
 * In Comments: Explain in 2 lines why the TreeSet does not compare every new element 
 * against all existing elements in the set (relating to its $O(\log n)$ Red-Black Tree 
 * structure).
 * tree set will not compare the new elements because compareTo() method compares 
 * if 0 then it will consider as a same if -ve then it will skip the right part of tree
 * if +ve then it will skip the left part of the tree
 * 
 * */
 