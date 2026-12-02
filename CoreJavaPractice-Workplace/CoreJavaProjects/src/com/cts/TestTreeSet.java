package com.cts;

import java.util.TreeSet;

public class TestTreeSet {
	
	public static void main( String[] args ) {

		TreeSet<Integer> ts = new TreeSet<>();
		ts.add( 30 );
		ts.add( 40 );
		ts.add( 10 );
		ts.add( 20 );
		System.out.println( ts );
		
		TreeSet<String> tstr = new TreeSet<>();
		tstr.add("Item 3");
		tstr.add("Item 1");
		tstr.add("Item 2");
		tstr.add("Item 5");
		System.out.println( tstr );
		
	}
	
}
