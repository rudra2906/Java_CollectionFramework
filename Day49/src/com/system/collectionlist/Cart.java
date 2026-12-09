package com.system.collectionlist;

import java.util.ArrayList;

public class Cart {
	
	public static void main(String[] args) {
		//container which will hold the value
		ArrayList<String> cart = new ArrayList<>();
		
		cart.add("Wafers");
		cart.add("kurkure");
		cart.add(null);
		cart.add(null);
		cart.add("kurkure");
		cart.add("CholeBhature");
		
		
		System.out.println(cart);
	}

}
