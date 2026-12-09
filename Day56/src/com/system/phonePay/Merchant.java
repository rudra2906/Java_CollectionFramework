package com.system.phonePay;

import java.util.Objects;

public class Merchant {

	// attributes: merchantId, shopName, upiHandle, city
	private String merchantId;
	private String shopName;
	private String upiHandle;
	private String city;

	public Merchant(String merchantId, String shopName, String upiHandle, String city) {
		this.merchantId = merchantId;
		this.shopName = shopName;
		this.upiHandle = validate(upiHandle.toLowerCase());
		this.city = city;
	}

	private String validate(String value) {
		if (value != null && value.contains("@")) {
			return value;
		}
		return value;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Merchant) {
			Merchant user = (Merchant) obj;
			return user.merchantId.equals(this.merchantId) && user.upiHandle.equals(this.upiHandle);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return merchantId.hashCode() + upiHandle.hashCode();
	}

	@Override
	public String toString() {
		return "Merchant Id: " + this.merchantId + " Shop Name: " + this.shopName + " Upi Handle: " + this.upiHandle
				+ " City: " + this.city;
	}
	
}
