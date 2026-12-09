package com.system.employeeonboarding;

import java.util.Objects;

public class Employee {

	private String empId;
	private String fullName;
	private String corporateEmail;
	private String department;

	public Employee(String empId, String fullName, String corporateEmail, String department) {
		this.empId = empId;
		this.fullName = fullName;
		this.corporateEmail = (validateEmail(corporateEmail)).toLowerCase();
		this.department = department;
	}

	private String validateEmail(String value) {
		String result = "Not Defined";
		try {
			value.contains("@");
			result = value;
			return result;
		} catch (NullPointerException e) {
			System.out.println("[Error] your email id is not correct");
			return result;
		} catch (Exception e) {
			System.out.println("[Error] Unexpected Error.");
			return result;
		}

	}

	public String getEmpId() {
		return this.empId;
	}

	public String getFullName() {
		return fullName;
	}

	public String getCorporateEmail() {
		return corporateEmail;
	}

	public String getDepartment() {
		return department;
	}

	@Override
	public String toString() {
		return "Employee Id: " + this.empId + " Full Name: " + this.fullName + " Corporate EmailID: "
				+ this.corporateEmail + " Department: " + this.department;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Employee) {
			Employee emp = (Employee) obj;
			if (emp.empId.equals(this.empId) && emp.corporateEmail.equals(this.corporateEmail)) {
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.empId,this.corporateEmail);
	}

}
