package com.system.practisedetreefication;

public class ClassRoom {

	private String student;
	private String id;

	public ClassRoom(String student, String id) {
		this.student = student;
		this.id = id;
	}

	@Override
	public int hashCode() {
		return 1;
	}

}
