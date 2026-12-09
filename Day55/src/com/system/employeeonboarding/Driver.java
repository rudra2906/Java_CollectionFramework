package com.system.employeeonboarding;

import java.util.*;

public class Driver {

	public static void main(String[] args) {

		Employee emp1 = new Employee("id1", "Rudransh Patel", "rUdy@gmail.com", "Java Developer");
		Employee emp2 = new Employee("id1", "Vidit", "vidit@gmail.com", "developer");

		Employee emp3 = new Employee("id2", "Ishit", "ishitverma@gmail.com", "merndev");
		Employee emp4 = new Employee("id3", "ayush", "ayush@gmail.com", "PENtester");
		Employee emp5 = new Employee("id4", "himanshu", "harsh@gmail.com", "dev");

		HashSet<Employee> employees = new HashSet<>();
		System.out.println();
		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);
		employees.add(emp4);
		employees.add(emp5);
		
		
		System.out.println(employees.size());
		System.out.println(-1630235132 & employees.size()-1); // same hash for id 3
		System.out.println(461368628 & employees.size()-1); // same hash id 4
		
		
		
		
	}
}
