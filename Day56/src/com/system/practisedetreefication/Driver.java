package com.system.practisedetreefication;

import java.util.*;

public class Driver {

	public static void main(String[] args) {

		ClassRoom classroom = new ClassRoom("s1", "s7");
		ClassRoom classroom2 = new ClassRoom("s2", "s7");
		ClassRoom classroom3 = new ClassRoom("s3", "s7");
		ClassRoom classroom4 = new ClassRoom("s4", "s7");
		ClassRoom classroom5 = new ClassRoom("s5", "s7");
		ClassRoom classroom6 = new ClassRoom("s6", "s7");
		ClassRoom classroom7 = new ClassRoom("s7", "s7");
		ClassRoom classroom8 = new ClassRoom("s8", "s7");
		ClassRoom classroom9 = new ClassRoom("s9", "s7");

		Set<ClassRoom> classes = new HashSet<>(64);

		classes.add(classroom);
		classes.add(classroom);
		classes.add(classroom2);
		classes.add(classroom3);
		classes.add(classroom4);
		classes.add(classroom5);
		classes.add(classroom6);
		classes.add(classroom7);
		classes.add(classroom8);
		classes.add(classroom9);

		classes.remove(classroom);
		classes.remove(classroom2);
		classes.remove(classroom3);
		classes.remove(classroom4);
		classes.remove(classroom5);
		classes.remove(classroom6);
		classes.remove(classroom7);
		classes.remove(classroom8);
		classes.remove(classroom9);
		
		
	}

}
