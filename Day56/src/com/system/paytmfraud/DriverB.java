package com.system.paytmfraud;

import java.util.HashSet;

public class DriverB {

	public static void main(String args[]) {
		HashSet<FintechModelB> fintechModelB = new HashSet<>(64);
		
		FintechModelB m1 = new FintechModelB("8770400437", "Rudy"); //787
		FintechModelB m2 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m3 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m4 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m5 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m6 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m7 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m8 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m9 = new FintechModelB("8770400437", "Rudy");
		FintechModelB m10 = new FintechModelB("8770400437", "Rudy");
		
		fintechModelB.add(m1);
		fintechModelB.add(m2);
		fintechModelB.add(new FintechModelB("781857410", "Ayush"));
		fintechModelB.add(new FintechModelB("781857", "Soham"));
		System.out.println(fintechModelB.size());
		fintechModelB.add(m3);
		fintechModelB.add(m4);
		fintechModelB.add(m5);
		fintechModelB.add(m6);
		fintechModelB.add(m7);
		fintechModelB.add(m8);
		fintechModelB.add(m9);
		
		fintechModelB.remove(m9);
		fintechModelB.remove(m8); //787
		fintechModelB.remove(m7);
		fintechModelB.remove(m6);
	
		/*
		 * this will return false because here the hash value will be same so it will find
		 * the exact bucket but then it will checks the equals method it is not overriden then
		 * it will give false
		 * */
		boolean removeResult = fintechModelB.remove(new FintechModelB("8770400437", "Rudy"));
		System.out.println(removeResult);
		
		System.out.println(fintechModelB.size());
		
	}
}

/*
 * when we override the hashCode then particular index duplicay will increase in
 * single bucket
 */