package com.system.linkedlist;

import java.util.*;

public class Driver {

	public static void main(String[] args) {


		LinkedList<String> list = new LinkedList<>();
		list.add("Rudransh");  //null | node1(Rudransh) | next->vidit <-prev| node2(vidit) |next (ishit) -> 
		list.add("vidit");
		list.add("ishit");
		list.add("akash");
		list.add("Himanshu");
		list.add("Ayush");
		
		System.out.println("List is : "+ list);

	}

}
/*
 * linked list -> It is the class in collection framework. which contains the node that 
 * are link between each other node stores the data and next node address
 * in java there is doubly linked list which stores the data and address of next node and previous node
 *  	
 *  time complexity -> time complexity of linked list 
 *  when random access is done the time complexity is -> O(n)
 *  and when we try to add/remove element in between then --> O(1) to add/remove but O(n) --> to reach there 
 *  
 */
