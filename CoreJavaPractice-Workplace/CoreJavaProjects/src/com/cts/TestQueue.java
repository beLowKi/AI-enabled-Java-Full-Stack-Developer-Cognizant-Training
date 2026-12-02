package com.cts;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class TestQueue {
	
	public static void main( String[] args ) {

		Queue<Integer> q = new LinkedList<>();
		q.add( 1 );
		q.add( 2 );
		q.add( 3 );
		q.add( 3 );
		q.add( 5 );
		q.add( 1 );
		System.out.println( q );
		
		System.out.println( "Front element of the queue: " + q.peek() );
		System.out.println( "Front element of the queue: " + q.element() );
		System.out.println( "Pulled element: " + q.poll() );
		System.out.println( "Pulled element: " + q.remove() );
		System.out.println( "Pulled element: " + q.poll() );
		System.out.println( "Pulled element: " + q.poll() );
		System.out.println( q );
		
	}
	
}
