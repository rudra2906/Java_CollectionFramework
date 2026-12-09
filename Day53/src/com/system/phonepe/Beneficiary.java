package com.system.phonepe;

import java.util.Objects;

public class Beneficiary {

	private String upiId;
	private String nickName;
	private String ifscCode;
	private boolean isVerified;

	public Beneficiary(String upiId, String nickName, String ifscCode, boolean isVerified) {
		this.upiId = upiId;
		this.nickName = nickName;
		this.ifscCode = ifscCode;
		this.isVerified = isVerified;
	}

	public String getUpiId() {
		return this.upiId;
	}

	public String nickName() {
		return this.nickName;
	}

	public String ifscCode() {
		return this.ifscCode;
	}

	public boolean isVerified() {
		return this.isVerified;
	}

	@Override
	public String toString() {
		return "Upi Id: " + this.upiId + "Nick name: " + this.nickName + "Ifsc Code: " + this.ifscCode + "Verified: "
				+ this.isVerified;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}
		try {

			if (obj instanceof Beneficiary) {
				Beneficiary beneficiary = (Beneficiary) obj;
				if (beneficiary.upiId.equalsIgnoreCase(this.upiId)
						&& beneficiary.ifscCode.equalsIgnoreCase(this.ifscCode)) {
					return true;
				}
				return false;
			} else {
				return false;
			}
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
			return super.equals(obj);
		}

	}

	@Override
	public int hashCode() {
		String upiIdLowerCase = "Not Defined";
		String ifscCodeLowerCase = "Not Defined";
		try {
			upiIdLowerCase = this.upiId.toLowerCase();
			ifscCodeLowerCase = this.ifscCode.toLowerCase();
		} catch (NullPointerException e) {
			System.out.println("[Error] value is null.");
		} catch (Exception e) {
			System.out.println("[Unexpected Error] " + e.getMessage());
		}
		return Objects.hash(upiIdLowerCase, ifscCodeLowerCase);

	}

}
