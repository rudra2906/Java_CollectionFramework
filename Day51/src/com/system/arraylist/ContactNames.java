package com.system.arraylist;

import java.util.ArrayList;

public class ContactNames {
	public static void main(String[] args) {
		ArrayList<String> contact = new ArrayList<>();
		contact.add("Rudransh");
		contact.add("Ishit");
		contact.add("Vidit");
		contact.add("Ayush");
		contact.add("akash");
		
		System.out.println(contact);
		contact.remove(2); // tc--> of array list will be O(n) because the element will be shifting to left after removing as array store in contigious memeory location 
		System.out.println(contact);
		
		contact.get(1);//time complexity --> of arraylist will be constant time because in array element is stored in contigious memory allocation based on formula 
		//base address+(index * space)

	}
}
