package com.system.emergencycoach;

import java.util.LinkedList;

public class TrainTicket {

	public static void main(String args[]) {

		LinkedList<String> passengerName = new LinkedList<>();

		passengerName.add("Rudransh Patel");
		passengerName.add("Ishit");
		passengerName.add("Ayush");
		passengerName.add("Himanshu");

		passengerName.addFirst("Abdal");  // tc -> O(1)
		passengerName.addFirst("vidit"); // tc-> O(1)

		passengerName.add("Rudransh Patel"); 

		System.out.println(passengerName);

		passengerName.remove(passengerName.size() - 1); // tc-> O(1)

		passengerName.removeFirst(); // tc-> O(1)

		System.out.println(passengerName);
		
		System.out.println("First Passenger Name: "+ passengerName.peekFirst());
		System.out.println("Last Passenger Name: "+ passengerName.peekLast());

	}

}
