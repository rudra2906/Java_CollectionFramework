package com.system.practise;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Practise {

	public static void main(String[] args) {

		int size = 1000;

		Set<Integer> eId = new TreeSet<>();
		Set<Integer> number = new LinkedHashSet<>();
		Set<Integer> rollNumber = new HashSet<>();

		for (int i = 0; i < size; i++) {
			eId.add(i);

		}
		for (int i = 0; i < size; i++) {
			number.add(i);
			// number.contains(i);
		}
		for (int i = 0; i < size; i++) {
			rollNumber.add(i);
			// rollNumber.contains(i);
		}
		double beforeTime = System.nanoTime();

		for (int i = 0; i < size; i++) {
			// eId.add(i);
			eId.contains(i);
		}
//		eId.add(1);
//		eId.add(2);
//		eId.add(3);
//		eId.add(3);

		double afterTime = System.nanoTime();

		double totalTimeSet = afterTime - beforeTime;
		System.out.println("tree Set: " + totalTimeSet);// 695600.0 - linked hash set
		System.out.println(eId);

		// 448400.0 hashset

		double beforeTimelinkedHashSet = System.nanoTime();

		for (int i = 0; i < size; i++) {
			// eId.add(i);
			eId.contains(i);
		}
//		number.add(1);
//		number.add(2);
//		number.add(3);
//		number.add(3);

		double afterTimeLinkedHashSet = System.nanoTime();

		double totalTimeLinkedHashSet = afterTimeLinkedHashSet - beforeTimelinkedHashSet;
		System.out.println("Linked HashSet: " + totalTimeLinkedHashSet);
		System.out.println(number);
		double beforeTimeHashSet = System.nanoTime();

		for (int i = 0; i < size; i++) {
			// eId.add(i);
			eId.contains(i);
		}
//		rollNumber.add(1);
//		rollNumber.add(2);
//		rollNumber.add(3);
//		rollNumber.add(3);

		double afterTimeHashSet = System.nanoTime();

		double totalTimeHashSet = afterTimeHashSet - beforeTimeHashSet;
		System.out.println("HashSet: " + totalTimeHashSet);
		System.out.println(rollNumber);

	}

}
