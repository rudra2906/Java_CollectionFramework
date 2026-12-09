package com.system.confusion;

import java.io.IOException;
import java.sql.SQLClientInfoException;
import java.util.HashSet;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) {
		Set<Number> number = new HashSet<>();

		number.add(1);
		number.add(1L);
		number.add((short) 1);

		System.out.println(number.size());

	}
}
