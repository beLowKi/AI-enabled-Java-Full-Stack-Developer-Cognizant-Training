package com.cts;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestLinkedList {
	
	public static void main( String[] args ) {
		
		System.out.println( "Testing LinkedList\n" );
		List<String> list = new LinkedList<>();
		list.add("Item 1");
		list.add("Item 2");
		list.add("Item 2");
		list.add("Item 3");
		list.add("Item 4");
		
		// Print entire list 
		System.out.println( "Regular print" );
		System.out.println( list );
		
		// Print each item on new line
		System.out.println( "\nFor loop" );
		for (int i = 0; i < list.size(); i++) {
			System.out.println( list.get(i) );
		}
		
		// Enhanced print each item on new line
		System.out.println( "\nEnhanced for loop" );
		for ( String item: list ) {
			System.out.println( item );
		}
		
		// Using iterator
		System.out.println( "\nUsing iterator" );
		Iterator<String> iter = list.iterator();
		while (iter.hasNext()) {
			System.out.println( iter.next() );
		}
		
		// Using ListIterator
		System.out.println( "\nUsing list iterator - forward and backward" );
		ListIterator<String> liter = list.listIterator();
		while (liter.hasNext()) {
			System.out.println( liter.next() );
		}
		System.out.println();
		while (liter.hasPrevious()) {
			System.out.println( liter.previous() );
		}
		
	}
	
}
