package com.system.customersupportqueue;

import java.util.LinkedList;

public class TicketService {

	public LinkedList<String> getInitialTickets() {
		LinkedList<String> ticket = new LinkedList<>();

		ticket.add("TKT-101");
		ticket.add("TKT-102");
		ticket.add("TKT-103");
		ticket.add("TKT-104");

		return ticket;

	}

}

/*
 * Question 2: Customer Support Ticket Queue (Ends Operations) Service Class
 * (TicketService): Create a method getInitialTickets() that returns a
 * LinkedList<String> with 4 regular ticket IDs ("TKT-101", "TKT-102",
 * "TKT-103", "TKT-104").
 * 
 * Driver Class:
 * 
 * Add an urgent VIP ticket "VIP-999" at the beginning using addFirst().
 * 
 * Add a new regular ticket "TKT-105" at the end using addLast().
 * 
 * Print the first and last tickets using getFirst() and getLast().
 * 
 * Resolve (remove) the first ticket using removeFirst() and print the remaining
 * queue.
 * 
 * State the time complexity of addFirst() and removeFirst() in a comment.
 * 
 * the time complexity of addFirst() is O(1) and removeFirst() is O(1) as it does not store element in contigeous it is stored in nodes and 
 * for the first it does not require to traverse so tc will be O(1)
 * 
 */
