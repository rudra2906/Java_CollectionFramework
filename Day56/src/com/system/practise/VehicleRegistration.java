package com.system.practise;

import java.util.Objects;

public class VehicleRegistration {

	private String vehicleName;
	private String regNumber;

	public VehicleRegistration(String vehicleName, String regNumber) {
		this.vehicleName = vehicleName;
		this.regNumber = regNumber;
	}

	@Override
	public boolean equals(Object obj) {
		VehicleRegistration vehicle = (VehicleRegistration) obj;

		return vehicle.regNumber.equals(this.regNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(regNumber);
	}

}


