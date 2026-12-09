package com.system.set;

import java.util.HashSet;
import java.util.Set;

public class Order {

	public static void main(String[] args) {
		
		String value = "chole bhature";
		int hashCode = value.hashCode();
		
		System.out.println(hashCode);
		int n = 16;
		int index = hashCode & (n-1);
		
		System.out.println(index);
		
		
		int spreadHash = hashCode^(hashCode>>>16);
		
		System.out.println(spreadHash & 15);
		
		/*
		 * how uniquiness is maintained in set
		 * internally first the hashcode is generated then that has code is 
		 * bitwise operator & with (n-1) so it will get the unique value
		 * but hashcollision till java 7 there was a problem of hashcollison 
		 * 
		 * so spread hash 
		 */
		
		Set<String> order = new HashSet<String>();
		
		order.add("chole bhature");
		order.add("chole bhature");
		order.add("chole kulche");
		order.add("chole chawal");

	}

}
