
package com.system.paytmfraud;

public class FintechModelB {

	private String pnrNumber;
	private String passengerName;

	public FintechModelB(String pnrNumber, String passengerName) {
		this.pnrNumber = pnrNumber;
		this.passengerName = passengerName;
	}

	public String getPnrNumber() {
		return this.pnrNumber;
	}

	public String getPassengerName() {
		return this.passengerName;
	}

	@Override
	public int hashCode() {
		return pnrNumber.hashCode();
	}

}
