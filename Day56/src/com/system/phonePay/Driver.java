package com.system.phonePay;

import java.util.*;

public class Driver {

	public static void main(String[] args) {

		Set<Merchant> merchants = new HashSet<>(20);

		// Merchant m1 = new Merchant("rudy29", "rudymarts", "ruds@gmail.com", "Bhopal"
		// );

		for (int i = 0; i <= 23; i++) {
			merchants.add(new Merchant("rudy29" + i, "rudymarts" + i, "ruds@gmail.com" + i, "Bhopal" + i));
		}

		Merchant dup2 = new Merchant("Ayush", "AyushRetail", "aysuh@gmail.com", "indore");
		Merchant dup3 = new Merchant("Ayush", "AyushRetail", "aysuh@gmail.com", "indore");
		
		merchants.add(dup2);
		merchants.add(dup3);
		System.out.println();
		
		System.out.println("Size: "+ merchants.size());
		
		

	}
}

/*
 * Print the total unique count, explain in a 2-line comment why passing 20 results in a threshold of
 *  24 (not 15), and state on which exact unique insertion the capacity doubles from 32 to 64.
 *  
 *  Java say that threashold is custom capacity should be in power of 2 other wise it will give the 
 *  if it lies in between 18 to 32 then it will give the capacity 32 threashold will be 24 as it saves the 
 *  rehashing process as it is very expensive process
 *  
 */
