package com.system.traincoachmanagement;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		TrainService serviceCoach = new TrainService();
		LinkedList<String> coaches = serviceCoach.getCoaches();

		coaches.add(2, "Pantray-Car");

		coaches.remove(4);
		System.out.println(coaches);

		for (String coach : coaches) {
			System.out.println(coach);
		}
	}

}
/*
 * Print the updated coach sequence and add a 2-line comment explaining why
 * LinkedList handles this middle insertion without shifting elements in memory.
 * --> Linkedlist does not stores data in contageiously like array list it store in
 *  the node. node that has previous node address and data/message and the next node address 
 *  that why when we add or remove element the it is done at constant time O(1)
 *  
 */
