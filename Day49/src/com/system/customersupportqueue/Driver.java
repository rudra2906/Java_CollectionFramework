package com.system.customersupportqueue;

import java.util.*;

public class Driver {

	public static void main(String[] args) {
		TicketService ticket = new TicketService();
		LinkedList<String> ticketService = ticket.getInitialTickets();

		ticketService.add(0, "VIP-999");

		ticketService.add("TKT-105");

		System.out.println(ticketService.getFirst());
		System.out.println(ticketService.getLast());

		ticketService.removeFirst();

		for (String tickets : ticketService) {
			System.out.println(tickets);
		}
	}
}

/*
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
 */