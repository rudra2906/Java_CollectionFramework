package com.system.sethashcode;

class Check{}
public class Uniquiness {

	
	public static void main(String[] args) {

		String s = "Rudransh"; //611470579
		String s1 = new String("Rudransh");

		System.out.println(s.hashCode() +" "+s1.hashCode());
		
		
		Check check1 = new Check();
		Check check2 = new Check();
		
		
		System.out.println(check1.hashCode() +"  "+ check2.hashCode());
		System.out.println(check1.equals(check2));
		
		
	}
}

// if two object is equal then their hashcode is same
//