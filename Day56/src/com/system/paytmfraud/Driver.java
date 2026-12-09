package com.system.paytmfraud;

import java.util.*;

public class Driver {

	public static void main(String[] args) {

		Set<FintechModelA> fintechModels = new HashSet<>();
		fintechModels.add(new FintechModelA("ORUPP9374H", "97818615415"));

		fintechModels.add(new FintechModelA("ORUPP9374H", "97818615415"));

		System.out.println(fintechModels.size());

		System.out.println(fintechModels.contains(new FintechModelA("FODPP8329U", "6745186341")));

	}
}
/*
 * when im overriding the equals method without overriding the hash Code then it
 * will store the duplicate elements across the bucket and then core
 * functionality of set will not remain
 */
