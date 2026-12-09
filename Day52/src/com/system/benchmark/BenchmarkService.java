package com.system.benchmark;

import java.util.*;

public class BenchmarkService {

	public double timeMeasureAdding(List<Order> list) {
		double startTime = System.nanoTime();

		for (int i = 0; i < 50000; i++) {
			list.add(0, new Order("i: " + i, "500" + i));
		}

		double endTime = System.nanoTime();

		double totalTime = (endTime - startTime) / 1_000_000.0; // time taken to add element in start

		System.out.println("Total Time require to complete: " + totalTime);

		return totalTime;
	}

	public double timeMeasureMiddle(List<Order> list) {
		int middleIndex = list.size() / 2;
		double startTime = System.nanoTime();

		for (int i = 0; i < 50000; i++) {
			list.get(middleIndex);
		}
		double endTime = System.nanoTime();
		double result = (endTime - startTime) / 1000000.0;
		System.out.println("Total Time require to complete: " + result);
		return result;
	}

	public static void main(String[] args) {
		ArrayList<Order> order = new ArrayList<>();
		BenchmarkService bs = new BenchmarkService();
		double arrayTotalTime = bs.timeMeasureAdding(order);

		LinkedList<Order> order1 = new LinkedList<>();
		double linkedListTotalTime = bs.timeMeasureAdding(order1);

		System.out.print("Which list will take more time to insert at first: ");
		if (arrayTotalTime < linkedListTotalTime) {
			System.out.println("LinkedList");
		} else {
			System.out.println("array");
		}

		System.out.println("********************************************");

		ArrayList<Order> menu = new ArrayList<>();
		LinkedList<Order> menu2 = new LinkedList<>();
		for (int i = 0; i < 50000; i++) {
			menu.add(new Order("i" + i, "j" + i));
			menu2.add(new Order("i" + i, "j" + i));
		}

		double arrayList = bs.timeMeasureMiddle(menu);
		double linkedList = bs.timeMeasureMiddle(menu2);
		
		System.out.println(menu2.contains(new Order("i" + 1, "j" + 1)));

		System.out.print("Which list took more time on Random Access element: ");
		if (arrayList < linkedList) {
			System.out.println("Linked List");
		} else {
			System.out.println("arrayList");
		}

	}

}
