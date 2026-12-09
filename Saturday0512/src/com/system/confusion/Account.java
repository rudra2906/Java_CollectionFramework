package com.system.confusion;

public class Account {

	private String status;

	public Account(String status) {
		this.status = status;
	}

	public void setStatus(String value) {
		this.status = value;
	}

	public String getStatus() {
		return this.status;
	}

	@Override
	public boolean equals(Object obj) {
		Account acc = (Account) obj;
		return acc.status.equals(this.status);
	}

	@Override
	public int hashCode() {
		return this.status.hashCode();
	}
}
