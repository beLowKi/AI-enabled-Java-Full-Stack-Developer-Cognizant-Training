package com.cts.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestStudent {
	
	public static void main( String[] args ) {

		List<Student> list = new ArrayList<>();
		list.add(new Student( 1, "Malcolm", 22 ));
		list.add(new Student( 2, "Jimmy", 21 ));
		list.add(new Student( 3, "Karla", 27 ));
		
		Collections.sort(list);
		
		for (Student s : list) {
			System.out.println( s );
		}
		
	}
	
}
