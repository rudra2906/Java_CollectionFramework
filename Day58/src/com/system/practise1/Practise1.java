package com.system.practise1;

import java.util.*;
public class Practise1 {

	public static void main(String args[]) {
		Products p1 = new Products("Iphone", "IP848");
		Products p2 = new Products("samsung", "SA878");
		Products p3 = new Products("Nokia", "N7");
		Products p4 = new Products("samsung", "SA878");
		Products p5 = new Products("Nokia", "N3310");
		Products p6 = new Products("Iphone", "IP16");

		Set<Products> products =new TreeSet<>();
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		
		System.out.println(products.size());
		
		for(Products p : products) 
		{
			System.out.println(p);
		}
		
	}

}
