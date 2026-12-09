package com.system.tatkalwaitlist;

public class Booking implements Comparable<Booking> {

	private String pnrNumber;
	private String passengerName;
	private String coachCode;
	private String berthNumber;

	public Booking(String pnrNumber, String passengerName, String coachCode, String berthNumber) {
		this.pnrNumber = pnrNumber;
		this.passengerName = passengerName;
		this.coachCode = coachCode;
		this.berthNumber = berthNumber;
	}

	public String getPnrNumber() {
		return pnrNumber;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public String getCoachCode() {
		return coachCode;
	}

	public String getBerthNumber() {
		return berthNumber;
	}

	@Override
	public int compareTo(Booking o) {

		int result = this.coachCode.compareTo(o.coachCode);
		if (result == 0) {
			result = this.berthNumber.compareTo(o.berthNumber);
			if (result == 0) {
				result = this.pnrNumber.compareTo(o.pnrNumber);
			}
		}

		return result;
	}

	@Override
	public boolean equals(Object obj) {
		Booking booking = (Booking) obj;
		return this.pnrNumber.equals(booking.pnrNumber);
	}

	@Override
	public int hashCode() {

		return this.pnrNumber.hashCode();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("***********************************");
		sb.append("\nPassenger Name: ").append(this.passengerName);
		sb.append("\nPnr Number: ").append(this.pnrNumber);
		sb.append("\nCoach Code: ").append(this.coachCode);
		sb.append("\nBerth Number: ").append(this.berthNumber);
		sb.append("\n***********************************");
		return sb.toString();
	}
}
