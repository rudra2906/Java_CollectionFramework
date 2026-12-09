package com.system.sellerratingleaderboard;

import java.util.*;
public class Driver {

	public static void main(String[] args) {
		
		SellerProfile profile1 = new SellerProfile("s1","Moms mart", 4.4, 3);
		SellerProfile profile2 = new SellerProfile("s2","Rudys mart", 4.1, 3);
		SellerProfile profile3 = new SellerProfile("s3","Moms mart", 4.4, 3);
		SellerProfile profile4 = new SellerProfile("s1","Moms mart", 4.4, 3);
		SellerProfile profile5 = new SellerProfile("s4","Pitaji Dhaba", 9.4, 3);
		SellerProfile profile6 = new SellerProfile("s6","Fast Food", 10, 5);
		
		Set<SellerProfile> marts = new TreeSet<>();
		
		marts.add(profile1);
		marts.add(profile2);
		marts.add(profile3);
		marts.add(profile4);
		marts.add(profile5);
		marts.add(profile6);
		
		System.out.println(marts.size());
		
		for(SellerProfile profile : marts) 
		{
			System.out.println(profile.toString());
		}
	}
	
}

/*
 * if we will not implements the Comparable then it will throw ClassCasteException unchecked exception 
 * 
 * */
