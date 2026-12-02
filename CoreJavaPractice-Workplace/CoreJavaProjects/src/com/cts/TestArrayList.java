package com.cts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class TestArrayList {

	public static void main( String[] args ) {
		
		List<String> list = new ArrayList<String>();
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
		
		// Other List methods
		System.out.println( "\nOther list methods" );
		System.out.println( "\tSize: " + list.size() );
		System.out.println( "\tContains 'Item 4': " + list.contains( "Item 4" ) );
		System.out.println( "\tContains 'Item 999': " + list.contains("Item 999") );
		System.out.println( "\tIndex of 'Item 4': " + list.indexOf( "Item 4" ) );
		System.out.println( "\tLast index of 'Item 2': " + list.lastIndexOf( "Item 2" ) );
		System.out.println();
		
		List items = new ArrayList();
		items.add("Item 1");
		items.add(5);
		
		for (Object item : items) {
			System.out.println( item );
			System.out.println( ((String) item).length() );
		}
	}
	
}
