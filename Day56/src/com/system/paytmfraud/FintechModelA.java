package com.system.paytmfraud;

public class FintechModelA {

	private String panNumber;
	private String accountHolderName;

	public FintechModelA(String panNumber, String accountHolderName) {
		this.panNumber = panNumber;
		this.accountHolderName = accountHolderName;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof FintechModelA) {
			FintechModelA modela = (FintechModelA) obj;
			return modela.panNumber.equals(this.panNumber);
		}

		return false;
	}

	public String getPanNumber() {
		return this.panNumber;
	}

	public String getAccountHolderName() {
		return this.accountHolderName;
	}
}
