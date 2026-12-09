package com.system.tatkalwaitlist;

import java.util.*;

public class Driver {

	public static void main(String[] args) {
		Booking booking1 = new Booking("8797644585", "Rudransh Patel", "D9", "79");
		Booking booking2 = new Booking("8799644585", "Rudransh Patel", "D2", "79");
		Booking booking3 = new Booking("8799644587", "Ishit verma", "D9", "82");
		Booking booking4 = new Booking("9646843838", "Ayush Pandey", "D9", "79");
		Booking booking5 = new Booking("8797644585", "Rudransh Patel", "D9", "79");

		// linkedhashSet
		Set<Booking> bookings = new LinkedHashSet<>();
		Set<Booking> bookingsSorted = new TreeSet<>();

		bookings.add(booking1);
		bookings.add(booking2);
		bookings.add(booking3);
		bookings.add(booking4);
		bookings.add(booking5);

		for(Booking booking: bookings) 
		{
			System.out.println(booking);
		}
		System.out.println(bookings.size());

		System.out.println("-------------------------------------");
		bookingsSorted.add(booking1);
		bookingsSorted.add(booking2);
		bookingsSorted.add(booking3);
		bookingsSorted.add(booking4);
		bookingsSorted.add(booking5);
		
		for(Booking sortedBooking: bookingsSorted) 
		{
			System.out.println(sortedBooking);
		}

		try {
			bookingsSorted.add(null);
		} catch (NullPointerException e) {
			System.out.println("[Error] Null value found.");
		}
	}

}
/*
 * What exact runtime exception Java throws if you add a custom object to a TreeSet
 *  before implementing Comparable (and why overriding equals()/hashCode() alone cannot prevent
 *   it).
 *   
 *  before implementing Comparable interface if i try to add element to treeSet then it 
 *  will throw the ClassCastException 
 *  overriding the equals and hashCode method alone cannot prevent because it does not use the 
 *  hashCode and equals method it uses compareTo method it compare for uniqueness and sort the elements
 *  
 *  Why TreeSet throws NullPointerException on add(null) whereas HashSet and LinkedHashSet allow one null.
 *  because hashSet and LinkedHashSet handle the null value where as the TreeSet does not handle 
 *  implicitaly null value before the operation 
 * */

/*
 * LinkedHashSet-> It is a container that store the unique elements and insertion order is preserved
 * it contains the two extra pointer head and tails so it becomes the doubly linked list
 * it uses a hashCode and equals method for uniqueness so that time complexity will be O(1) constant time
 * */
