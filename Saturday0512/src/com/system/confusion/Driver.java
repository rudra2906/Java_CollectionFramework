package com.system.confusion;

import java.util.HashSet;

public class Driver {

	public static void main(String[] args) {

		Account acc = new Account("Activate"); // 100

		HashSet<Account> accounts = new HashSet<Account>();

		accounts.add(acc);

		System.out.println();

		acc.setStatus("Closed");

		accounts.add(acc);
		boolean result = accounts.contains(acc);
		System.out.println(result);

		boolean resultOfRemove = accounts.remove(acc);
		System.out.println(resultOfRemove);

		System.out.println();

	}
}
//-1591306187 - hashCode 
// 