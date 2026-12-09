package com.system.irctctatkal;

import java.util.*;

public class Station {

	public static void main(String[] args) {
		HashSet<String> stationCodes = new HashSet<>();

		stationCodes.add("SBC");
		stationCodes.add("PPI");
		stationCodes.add("NDLS");
		stationCodes.add("MAS");
		stationCodes.add("mas");
		stationCodes.add(null);
		stationCodes.add(null);

		System.out.println(stationCodes);
		System.out.println(stationCodes.size());

		System.out.println("Is ppi present or Not: " + stationCodes.contains("ppi")); // java is case sensitive
		System.out.println("Is PPI present or Not: " + stationCodes.contains("PPI")); // java is case sensitive
		/*
		 * tc will be O(1) -> constant time first the hashCode is generated then
		 * spreadHash is generated with that hash code. bitwise operator is done on then
		 * capacity - 1 then it will be check on that index
		 */

		stationCodes.remove("SBC");

		for (String station: stationCodes) {

			try {
				System.out.println(station.toUpperCase());
			} catch (NullPointerException e) {
				 System.out.println("[Error ] Occured "+e.getMessage());
			}
			
		}
	}
}
/*
 * Inside the HashSet -> null is stored only once at the index 0 in hashSets bucket
 * "MAS" and "mas" is treated as the to different object because java is case sensitive and hashcode is generated
 * different of both string objects 
 */