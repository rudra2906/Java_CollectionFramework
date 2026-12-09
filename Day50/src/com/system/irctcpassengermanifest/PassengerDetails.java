package com.system.irctcpassengermanifest;

public class PassengerDetails {

	private String bookingId;
	private String passengerName;
	private int age;
	private String berthPrefernce;

	public PassengerDetails(String bookingId, String passengerName, int age, String berthPrefernce) {
		this.bookingId = bookingId;
		this.passengerName = passengerName;
		this.age = age;
		this.berthPrefernce = berthPrefernce;

	}

	public String getBookingId() {
		return this.bookingId;
	}

	public String getPassengerName() {
		return this.passengerName;
	}

	public int getAge() {
		return this.age;
	}

	public String getBerthPreference() {
		return this.berthPrefernce;
	}

	public String display() {
		StringBuilder sb = new StringBuilder();
		sb.append("\n********************");
		sb.append("\nBooking Id: ").append(bookingId);
		sb.append("\nPassenger Name: ").append(passengerName);
		sb.append("\nAge: ").append(age);
		sb.append("\nBerth Preference: ").append(berthPrefernce);
		return sb.toString();
	}

	@Override
	public boolean equals(Object obj) {
		PassengerDetails pD = (PassengerDetails) obj;
		return (this.bookingId == pD.bookingId && this.passengerName == pD.passengerName);
	}
}
