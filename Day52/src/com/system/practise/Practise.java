package com.system.practise;

import java.util.*;

public class Practise {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
		
		for(int i=0; i<list.size(); i++ ) {
			list.remove(i);
		} 
		System.out.println(list);  
	}
}
