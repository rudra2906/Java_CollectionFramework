package com.system.irctcstationcode;

import java.util.*;

public class Driver {

	public static void main(String args[]) {
		StationDirectory station = new StationDirectory();

		Set<String> stationCode = station.stationCode();

		System.out.println(stationCode.size());

		for (String codes : stationCode) {
			if(codes.contains("NDLS")) 
			{
				break;
			}
			System.out.println(codes);
		}

		try {
			stationCode.add(null);
		} catch (NullPointerException e) {
			System.out.println("TreeSet cannot store the null value please check the value");
		}
	}

}
/*
 * treeSet -> we cannot store the null value. it will throw the NullPointerException because it uses the
 * compareTo() method to compare and store that object 
 * where as hashSet and linkedHashSet allows the null value to store as it is checked there that if null
 * then it will store at index 0 if not present already
 * */
