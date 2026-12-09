package com.system.violationlab;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		
		HashSet<VehicleRegistration> vehicles = new HashSet<VehicleRegistration>();
		VehicleRegistration v1 = new VehicleRegistration("mp04", "rudy");
		VehicleRegistration v2 = new VehicleRegistration("mp04", "rudy");
		vehicles.add(v1);
		vehicles.add(v2);
		
		System.out.println(vehicles.size());
		System.out.println(v1.equals(v2));
		
		
	}
}

//not satisfying the contract of hash code and equals