package com.cts.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestStudentCompare {

	public static void main( String[] args ) {

		List<Student> list = new ArrayList<>();
		list.add(new Student( 1, "Malcolm", 22 ));
		list.add(new Student( 2, "Jimmy", 21 ));
		list.add(new Student( 3, "Karla", 27 ));
		
		System.out.println( "\nAge sorting" );
		Collections.sort(list, new AgeComparator());
		
		for (Student s : list) {
			System.out.println( s );
		}
		
		System.out.println( "\nName sorting" );
		Collections.sort(list, new NameComparator());
		
		for (Student s : list) {
			System.out.println( s );
		}
	}
	
}
