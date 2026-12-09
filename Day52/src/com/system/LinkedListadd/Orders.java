package com.system.LinkedListadd;

import java.util.LinkedList;

public class Orders {

	public static void main(String[] args) {
		LinkedList<String> mainCourse = new LinkedList<>();
		mainCourse.add("Punjabi Chole");
		mainCourse.add("Dal Makhani");
		mainCourse.add("Chur chur Naan");
		mainCourse.add("Paneer Punjabi");
		mainCourse.add("Hara Bhara Kebab");
		
		System.out.println("Main Course: "+ mainCourse);
		
		mainCourse.add(1,"Kurkuri Bhindi");

		System.out.println(mainCourse);
	}
}
