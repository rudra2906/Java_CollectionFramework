package com.system.practise;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {
		VehicleRegistration v1 = new VehicleRegistration("mp04", "rudy");
		VehicleRegistration v2 = new VehicleRegistration("mp04", "rudy");
		VehicleRegistration v3 = new VehicleRegistration("mp05", "Ishit");
		
		HashSet<VehicleRegistration> vehicles = new HashSet<>();
		
		vehicles.add(v1);
		vehicles.add(v2);
		
		System.out.println("Is equals: "+ v1.equals(v2));
		System.out.println("HashCode: "+ v1.hashCode() + "  "+ v2.hashCode());
		
		System.out.println("Size: "+ vehicles.size());
	}
	
}
