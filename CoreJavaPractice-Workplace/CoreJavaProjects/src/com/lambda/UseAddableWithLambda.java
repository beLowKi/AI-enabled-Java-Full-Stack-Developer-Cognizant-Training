package com.lambda;


import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;


public class UseAddableWithLambda {

	public static void main( String[] args ) {

		Addable ad1 = ( a, b ) -> ( a + b );
		Function<Integer, Integer> sqr = i -> ( i * i );
		Predicate<Integer> isEven = i -> ( i % 2 == 0 );

		System.out.println( ad1.add( 5, 10 ) );

		ArrayList<String> arr = new ArrayList<>();
		arr.add( "Item 1" );
		arr.add( "Item 2" );
		arr.add( "Item 3" );
		arr.add( "Item 4" );

		System.out.println( "\nArray items:" );
		arr.forEach( x -> System.out.println( "\t" + x ) );

		System.out.println( "\nWith function reference" );
		arr.forEach( System.out::println );

	}

}
