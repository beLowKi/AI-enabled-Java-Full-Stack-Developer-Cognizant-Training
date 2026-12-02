package com.cts;

import java.util.ArrayDeque;
import java.util.Deque;

public class TestDeque {

	public static void main( String[] args ) {

		Deque<Integer> dq = new ArrayDeque<>();
		
		// Adding to the end
		dq.addLast(10);
		dq.addLast(20);
		dq.addLast(30);
		dq.addLast(40);
		System.out.println( dq );
		
		// Adding to the front
		dq.addFirst(5);
		dq.addLast(50);
		System.out.println( dq );
		
		// Testing methods
		System.out.println();
		System.out.println( "First element: " + dq.peekFirst() );
		System.out.println( "Last element: " + dq.peekLast() );
		
		System.out.println( "\nPolling" );
		System.out.println( "First element: " + dq.pollFirst() );
		System.out.println( "Last element: " + dq.pollLast() );
		System.out.println( "Post-poll: " + dq );
		
	}
	
}
