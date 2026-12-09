package com.system.irctcstationcode;

import java.util.*;

public class StationDirectory {

	public Set<String> stationCode() {
		Set<String> stationCode = new TreeSet<>();
		stationCode.add("NDLS");
		stationCode.add("SBC");
		stationCode.add("MAS");
		stationCode.add("BPL");
		stationCode.add("SBC");
		stationCode.add("HWH");
		stationCode.add("ADI");

		return stationCode;
	}

}
/*
 * Tree set -> it is a container that store the unique value in a sorted manner. It does not use the hashCode
 * it uses the compareTo() method to compare and store the elements. it does not store the null value 
 * will give the NullPointerException 
 * compareTo() - 0 when it is same, +ve when first is grater, -ve when first is smaller
 * time complexity of treeset is -> O(log n )
 * */
