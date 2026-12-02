package com.cts;

import java.util.Stack;

public class TestStack {

	public static void main( String[] args ) {

		// Last In, First Out
		Stack<Integer> stack = new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		
		System.out.println( stack );
		System.out.println( "\nTop: " + stack.pop() );
		System.out.println( stack );
		
		System.out.println( "\nTop: " + stack.pop() );
		System.out.println( stack );
	}
	
}
