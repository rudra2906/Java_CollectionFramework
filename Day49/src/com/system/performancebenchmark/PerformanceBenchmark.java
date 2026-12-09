package com.system.performancebenchmark;

import java.util.*;
public class PerformanceBenchmark {

	public static void main(String[] args) {
		ArrayList<Integer> counting = new ArrayList<>(100000);
		LinkedList<Integer> countingLinked = new LinkedList<>();
		for( int i= 0; i<100000 ; i++) 
		{
			counting.add(i);
			countingLinked.add(i);
		}
		
		//test 1 to write
		long startTime = System.nanoTime();
		counting.add(0, 999);  
		long endTime = System.nanoTime();
		long totalTime = endTime-startTime;
		System.out.println("ArrayList writing: "+totalTime);
		
	
		long startTimeOfLinked = System.nanoTime();
		countingLinked.add(0, 999);
		long endTimeOfLinked = System.nanoTime();
		long totalTimeOfLinked = endTimeOfLinked-startTimeOfLinked;
		System.out.println("LinkedList writing: "+ totalTimeOfLinked);
		
		// test 2 to read
		long startTimeRead = System.nanoTime();
		counting.get(5000);  
		long endTimeRead = System.nanoTime();
		long totalTimeRead = endTimeRead-startTimeRead;
		System.out.println("ArrayList read: "+totalTimeRead);
		
		long startTimeOfLinkedRead = System.nanoTime();
		countingLinked.get(5000);
		long endTimeOfLinkedRead = System.nanoTime();
		long totalTimeOfLinkedRead = endTimeOfLinkedRead-startTimeOfLinkedRead;
		System.out.println("LinkedList Read: "+ totalTimeOfLinkedRead);
		//for writing
		//array list is O(n)taking more time as compared to linkedList arraylist stores data contagiously has full capacity now if 
		// we are adding new element in front then first it will search in ram for that contineous space then it will create new array 
		// with 50% more size then it will add
		
		// but in case of linked list O(1)--> it will do that in less time because it store data in nodes just adding one node in front
	
		//for reading
		//array list will take less time O(1) because it is store data contineous and it is suitable for random access
		// linked list will take more time O(n) because it store data in nodes with prev address and next address so it need to traverse 
		// from start
	}
	
}
