package com.system.violationlab;

public class VehicleRegistration {

	private String regNumber;
	private String ownerName;

	public VehicleRegistration(String regNumber, String ownerName) {
		this.regNumber = regNumber;
		this.ownerName = ownerName;

	}

	@Override
	public boolean equals(Object obj) {
		boolean result = false;
		if (!(obj instanceof VehicleRegistration)) {
			result = true;
		}
		if (obj != null) {
			VehicleRegistration vehicle = (VehicleRegistration) obj;
			return vehicle.regNumber.equals(this.regNumber);
		}
		return result;

	}

}
