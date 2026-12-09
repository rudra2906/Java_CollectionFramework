package com.system.phonepe;

import java.util.*;

public class Driver {

	public static void main(String[] args) {
		Set<Beneficiary> upiRegistry = new HashSet<>();
		
		
		upiRegistry.add(new Beneficiary("rudranshPatel@gmail.com", "Bhaiyu", "SBIOOOO453", true));
		upiRegistry.add(new Beneficiary("RUDRANSHPATEL@gmail.com", "GOLU", "SBIOOOO453", true));
		
		
		upiRegistry.add(new Beneficiary("shardul@gmail.com", "sdul", "SBIOOOO432", true));
		upiRegistry.add(new Beneficiary("dhoni@gmail.com", "MSD", "CNBOOOO453", true));
		
		System.out.println(upiRegistry.size()); //  this is because we have override the hashCode method
		// that give the same hash value whoes upid Id and ifsc code
		
		System.out.println(upiRegistry.contains(new Beneficiary("RUDRANSHPatel@gmail.com", "ruds", "SBIOOOO453", true)));
		/*
		 * first the hashCode will be generated 
		 * in this case hashCode will be generated of normalize case upiid and ifsccode
		 * then spreadHash is generated to avoid the hashcollison after that 
		 * bitwise & operator is applied to find the exact index
		 * then it actual element is compared by equals 
		 */
		
		//practise question some test cases
//		Beneficiary b1 = new Beneficiary("rudranshPatel@gmail.com", "Bhaiyu", "SBIOOOO453", true);
//		Beneficiary b2 = new Beneficiary("rudranshPatel@gmail.com", "Bhaiyu", "SBIOOOO453", true);
//		System.out.println(b1.equals(b2));
//		System.out.println(b1.hashCode());
//		System.out.println(b2.hashCode());
		
		
	}
}

/*
 * contract of HashCode()
 * if two object is equals then their hash code will be same 
 * if two hash Code is equals then it is not necessary that object is same 
 */
