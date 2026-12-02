package com.cts.comparable;

public class Student implements Comparable<Student> {

	int id;
	String name;
	int age;


	public Student( int id, String name, int age ) {

		this.id = id;
		this.name = name;
		this.age = age;

	}


	@Override
	public String toString() {

		return "Student [studentId=" + id + ", name=" + name + ", age=" + age + "]";

	}


	@Override
	public int compareTo( Student o ) {

		if ( this.age == o.age ) {
			return 0;
		}

		if ( this.age > o.age ) {
			return 1;
		}

		return -1;

	}

}
