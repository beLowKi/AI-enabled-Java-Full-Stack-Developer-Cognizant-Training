package com.cts;

import java.util.HashSet;
import java.util.Set;

public class TestSet {
	
	public static void main( String[] args ) {

		Set<String> set = new HashSet<>();
		set.add("Item 1");
		set.add("Item 2");
		set.add("Item 2");
		set.add("Item 3");
		set.add("Item 4");
		
		System.out.println( set );
		
		Set<String> set1 = new HashSet<>();
		set1.add("James");
		set1.add("Jimmy");
		set1.add("Johns");
		set.addAll(set1);
		
		System.out.println( set );
		System.out.println( set1 );
		
		if ( set.containsAll( set1 ) ) {
			System.out.println( "Set contains all of set1" );
		}
	}
	
}
